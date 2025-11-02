package domain

/**
 * Classe de dados que representa um produto simplificado para exibição de estoque.
 * Contém apenas as informações essenciais para apresentação do estoque de um produto.
 *
 * @property codigo O código identificador único do produto
 * @property nome O nome do produto
 * @property quantidade A quantidade atual do produto em estoque
 */
data class ProdutoExibirEstoque (
    val codigo: String,
    val nome: String,
    val quantidade: Int
)
