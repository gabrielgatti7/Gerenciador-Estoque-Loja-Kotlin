package service

import domain.Colecionavel
import domain.Eletronico
import domain.Produto
import domain.ProdutoBusca
import domain.Roupa
import repository.ProdutoRepository

/**
 * Serviço responsável por gerenciar operações relacionadas a produtos,
 * incluindo compra, venda e consultas de estoque.
 *
 * @property repository Repositório para persistência dos dados dos produtos
 */
class ProdutoService (private val repository: ProdutoRepository) {
    /**
     * Realiza a compra de um produto, adicionando ao estoque se não existir
     * ou atualizando a quantidade se já existir.
     *
     * @param produto O produto a ser comprado
     */
    fun comprarProduto(produto: Produto){
        val prodOuNulo = repository.obter(produto.codigo)
        if (prodOuNulo == null) {
            repository.adicionar(produto)
        }
        else {
            prodOuNulo.atualizarQuantidade(produto.quantidade)
            repository.atualizar(produto)
        }
    }

    /**
     * Realiza a venda de um produto, reduzindo sua quantidade no estoque.
     *
     * @param codigo Código identificador do produto
     * @param quantidade Quantidade a ser vendida
     */
    fun venderProduto(codigo: String, quantidade: Int) {
        val produto= repository.obter(codigo)
        if (produto != null) {
            produto.atualizarQuantidade(0 - quantidade)
            repository.atualizar(produto)
        }
    }

    /**
     * Realiza uma busca filtrada de produtos e retorna a soma das quantidades
     * dos produtos que atendem aos critérios de busca.
     *
     * @param produtoBusca Objeto contendo os critérios de busca
     * @return Soma das quantidades dos produtos encontrados
     */
    fun obterQuantidadeBusca(produtoBusca: ProdutoBusca): Int {
        var listaProdutos = repository.obterProdutos()

        if (produtoBusca.categoria != null) {
            if (produtoBusca.categoria == "ROUPA"){
                listaProdutos = listaProdutos.filter { it is Roupa }
            }
            else if (produtoBusca.categoria == "ELETRONICO"){
                listaProdutos = listaProdutos.filter { it is Eletronico }
            }
            else if (produtoBusca.categoria == "COLECIONAVEL"){
                listaProdutos = listaProdutos.filter { it is Colecionavel }
            }
        }
        if (produtoBusca.tipo != null){
            listaProdutos = listaProdutos.filter { (it is Roupa && it.tipo.toString() == produtoBusca.tipo)
                    || (it is Eletronico && it.tipo.valor == produtoBusca.tipo)
                    || (it is Colecionavel && it.tipo.toString() == produtoBusca.tipo) }
        }
        if (produtoBusca.tamanho != null){
            listaProdutos = listaProdutos.filter { (it is Roupa && it.tamanho.toString() == produtoBusca.tamanho)
                    || (it is Colecionavel && it.tamanhoCm == produtoBusca.tamanho!!.toFloat()) }
        }
        if (produtoBusca.corPri != null){
            listaProdutos = listaProdutos.filter { (it is Roupa && it.corPrimaria == produtoBusca.corPri) }
        }
        if (produtoBusca.corSec != null){
            listaProdutos = listaProdutos.filter { (it is Roupa && it.corSecundaria == produtoBusca.corSec) }
        }
        if (produtoBusca.versao != null){
            listaProdutos = listaProdutos.filter { (it is Eletronico && it.versao == produtoBusca.versao) }
        }
        if (produtoBusca.anoFab != null){
            listaProdutos = listaProdutos.filter { (it is Eletronico && it.anoFabricacao == produtoBusca.anoFab) }
        }
        if (produtoBusca.matFab != null){
            listaProdutos = listaProdutos.filter { (it is Colecionavel && it.material.toString() == produtoBusca.matFab) }
        }
        if (produtoBusca.relevancia != null){
            listaProdutos = listaProdutos.filter { (it is Colecionavel && it.relevancia.toString() == produtoBusca.relevancia) }
        }
        return listaProdutos.sumOf { it.quantidade }
    }

    /**
     * Obtém um mapa com o total de produtos em estoque por categoria.
     *
     * @return Mapa onde a chave é a categoria e o valor é a quantidade total em estoque
     */
    fun obterEstoqueCategorias(): Map<String, Int> {
        val listaProdutos = repository.obterProdutos()
        val mapaEstoqueCategorias = mutableMapOf<String, Int>()
        mapaEstoqueCategorias["ROUPA"] = listaProdutos.filter { it is Roupa }.sumOf { it.quantidade }
        mapaEstoqueCategorias["COLECIONAVEL"] = listaProdutos.filter { it is Colecionavel }.sumOf { it.quantidade }
        mapaEstoqueCategorias["ELETRONICO"] = listaProdutos.filter { it is Eletronico }.sumOf { it.quantidade }

        return mapaEstoqueCategorias
    }
}