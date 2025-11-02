package domain

/**
 * Classe responsável por gerenciar o balanço financeiro do sistema,
 * controlando valores gastos e recebidos para calcular o saldo.
 */
class Balancete {
    var valorGasto: Float = 0f
    var valorRecebido: Float = 0f
    val saldo: Float
        get() = valorRecebido - valorGasto

    /**
     * Adiciona um valor ao total de gastos.
     * @param valor Valor a ser adicionado aos gastos
     */
    fun adicionarValorGasto(valor: Float) {
        valorGasto += valor
    }

    /**
     * Adiciona um valor ao total recebido.
     * @param valor Valor a ser adicionado aos recebimentos
     */
    fun adicionarValorRecebido(valor: Float){
        valorRecebido += valor
    }
}