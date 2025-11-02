package repository

import domain.Produto
import domain.ProdutoExibirEstoque

/**
 * Interface que define operações para manipulação de produtos no repositório.
 */
interface ProdutoRepository {
    /**
     * Obtém um produto pelo seu código.
     * @param codigo O código do produto a ser buscado
     * @return O produto encontrado ou null se não existir
     */
    fun obter(codigo: String): Produto?

    /**
     * Retorna todos os produtos cadastrados no repositório.
     * @return Lista contendo todos os produtos
     */
    fun obterProdutos(): List<Produto>

    /**
     * Lista todos os produtos em estoque com suas respectivas quantidades.
     * @return Lista de produtos com informações de estoque
     */
    fun listarEstoque(): List<ProdutoExibirEstoque>

    /**
     * Adiciona um novo produto ao repositório.
     * @param produto O produto a ser adicionado
     */
    fun adicionar(produto: Produto)

    /**
     * Atualiza as informações de um produto existente.
     * @param produto O produto com as informações atualizadas
     */
    fun atualizar(produto: Produto)
}