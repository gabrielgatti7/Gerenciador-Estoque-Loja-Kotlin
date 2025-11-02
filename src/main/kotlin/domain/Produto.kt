package domain

/**
 * Classe abstrata que representa um produto genérico no sistema.
 * Contém as informações básicas e funcionalidades comuns a todos os tipos de produtos.
 */
abstract class Produto(
    var nome: String,
    var precoCompra: Float,
    var precoVenda: Float,
    var codigo: String,
    var quantidade: Int
) {
    /** Código do produto formatado de acordo com sua categoria */
    abstract val codigoFormatado: String

    /**
     * Atualiza a quantidade do produto em estoque.
     * @param quantidade Valor a ser adicionado (positivo) ou removido (negativo) do estoque
     * @throws IllegalArgumentException quando a quantidade resultante seria negativa
     */
    fun atualizarQuantidade(quantidade: Int) {
        if (this.quantidade + quantidade < 0) throw IllegalArgumentException("Não há estoque suficiente.")
        this.quantidade += quantidade
    }
}