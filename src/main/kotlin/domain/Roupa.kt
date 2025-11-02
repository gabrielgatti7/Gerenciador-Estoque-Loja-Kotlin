package domain

/**
 * Classe que representa uma peça de roupa no sistema.
 * Herda de [Produto] e adiciona características específicas de vestuário.
 *
 * @property tipo O tipo da peça de roupa
 * @property tamanho O tamanho da peça de roupa
 * @property corPrimaria A cor principal da peça
 * @property corSecundaria A cor secundária da peça (opcional)
 */
class Roupa (
    nome: String,
    precoCompra: Float,
    precoVenda: Float,
    codigo: String,
    quantidade: Int,
    var tipo: TipoRoupa,
    var tamanho: TamanhoRoupa,
    var corPrimaria: String,
    var corSecundaria: String?) : Produto (nome, precoCompra, precoVenda, codigo, quantidade) {
    override val codigoFormatado: String
        get() {
            return "R-$codigo"
        }

    /**
     * Define os tipos possíveis de roupas.
     * - CAMISA: Camisetas e similares
     * - MOLETON: Moletons
     * - ACESSORIO: Acessórios de vestuário
     */
    enum class TipoRoupa{
        CAMISA, MOLETON, ACESSORIO
    }

    /**
     * Define os tamanhos possíveis para as roupas.
     * - PP: Extra Pequeno
     * - P: Pequeno
     * - M: Médio
     * - G: Grande
     * - GG: Extra Grande
     * - XG: Extra Extra Grande
     * - XXG: Extra Extra Extra Grande
     */
    enum class TamanhoRoupa {
        PP, P, M, G, GG, XG, XXG
    }
}