package repository

import domain.Colecionavel
import domain.Eletronico
import domain.Produto
import domain.ProdutoBusca
import domain.ProdutoExibirEstoque
import domain.Roupa
import kotlin.collections.toTypedArray

/**
 * Implementação em memória do repositório de produtos.
 * Esta classe mantém os produtos armazenados em uma lista mutável durante a execução do programa.
 * Implementa todas as operações definidas na interface [ProdutoRepository].
 */
class ProdutoRepositoryInMemory : ProdutoRepository {
    /**
     * Lista mutável que armazena todos os produtos do repositório em memória.
     */
    private val produtos = mutableListOf<Produto>()

    override fun obter(codigo: String): Produto? {
        return produtos.find { it.codigo == codigo }
    }

    override fun obterProdutos(): List<Produto> {
        return produtos.toList()
    }

    override fun listarEstoque(): List<ProdutoExibirEstoque> {
        val listaEstoque = mutableListOf<ProdutoExibirEstoque>()
        for (p in produtos) {
            listaEstoque.add(ProdutoExibirEstoque(p.codigoFormatado, p.nome, p.quantidade))
        }
        return listaEstoque
    }

    override fun adicionar(produto: Produto) {
        produtos.add(produto)
    }

    override fun atualizar(produto: Produto) {
        // Não faz nada, pois o produto alterado no service
        // tem a mesma referência que o do mapa de produtos
    }
}