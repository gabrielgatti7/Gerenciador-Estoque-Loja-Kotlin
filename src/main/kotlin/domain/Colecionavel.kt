package domain

/**
 * Classe que representa um item colecionável no sistema.
 * Herda de [Produto] e adiciona características específicas de itens colecionáveis.
 *
 * @property tipo O tipo do item colecionável
 * @property material O material do qual o item é feito
 * @property tamanhoCm O tamanho do item em centímetros (opcional)
 * @property relevancia A classificação de raridade do item
 */
class Colecionavel (nome: String,
                    precoCompra: Float,
                    precoVenda: Float,
                    codigo: String,
                    quantidade: Int,
                    var tipo: TipoColecionavel,
                    var material: MaterialColecionavel,
                    var tamanhoCm: Float?,
                    var relevancia: RelevanciaColecionavel) : Produto (nome, precoCompra, precoVenda, codigo, quantidade) {
    override val codigoFormatado: String
        get() {
            return "C-$codigo"
        }

    /**
     * Define os tipos possíveis de itens colecionáveis.
     * - LIVRO: Itens do tipo livro
     * - BONECO: Itens do tipo boneco
     * - OUTROS: Outros tipos de itens colecionáveis
     */
    enum class TipoColecionavel {
        LIVRO, BONECO, OUTROS
    }

    /**
     * Define os materiais possíveis dos itens colecionáveis.
     * - PAPEL: Item feito de papel
     * - PLASTICO: Item feito de plástico
     * - ACO: Item feito de aço
     * - MISTURADO: Item feito de múltiplos materiais
     * - OUTROS: Item feito de outros materiais
     */
    enum class MaterialColecionavel {
        PAPEL, PLASTICO, ACO, MISTURADO, OUTROS
    }

    /**
     * Define os níveis de relevância/raridade dos itens colecionáveis.
     * - COMUM: Item de fácil obtenção
     * - MEDIO: Item de média raridade
     * - RARO: Item raro
     * - RARISSIMO: Item extremamente raro
     */
    enum class RelevanciaColecionavel {
        COMUM, MEDIO, RARO, RARISSIMO
    }
}