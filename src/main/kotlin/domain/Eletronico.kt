package domain

/**
 * Classe que representa um produto eletrônico no sistema.
 * Herda de [Produto] e adiciona características específicas de itens eletrônicos.
 *
 * @property tipo O tipo do produto eletrônico
 * @property versao A versão do produto eletrônico
 * @property anoFabricacao O ano em que o produto foi fabricado
 */
class Eletronico (nome: String,
                  precoCompra: Float,
                  precoVenda: Float,
                  codigo: String,
                  quantidade: Int,
                  var tipo: TipoEletronico,
                  var versao: Int,
                  var anoFabricacao: Int) : Produto (nome, precoCompra, precoVenda, codigo, quantidade) {
    override val codigoFormatado: String
        get() {
            return "E-$codigo"
        }

    /**
     * Define os tipos possíveis de produtos eletrônicos.
     * - VIDEOGAME: Consoles de videogame
     * - JOGO: Jogos eletrônicos
     * - PORTATIL: Dispositivos eletrônicos portáteis
     * - OUTROS: Outros tipos de produtos eletrônicos
     */
    enum class TipoEletronico (val valor: String) {
        VIDEOGAME ("VIDEO-GAME"), JOGO ("JOGO"), PORTATIL ("PORTATIL"), OUTROS ("OUTROS")
    }
}