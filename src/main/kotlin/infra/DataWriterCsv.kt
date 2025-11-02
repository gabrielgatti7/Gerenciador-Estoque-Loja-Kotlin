package infra

import domain.Balancete
import domain.ProdutoExibirEstoque
import java.io.File
import java.io.IOException

/**
 * Classe responsável por escrever dados em arquivos CSV.
 * Gerencia a escrita de relatórios de estoque, balancete e resultados de busca.
 *
 * @property caminhoDirSaida Caminho do diretório onde os arquivos CSV serão salvos
 */
class DataWriterCsv(caminhoDirSaida: String) {
    private val caminhoEstoqueGeral = "$caminhoDirSaida/estoque_geral.csv"
    private val caminhoEstoqueCategorias = "$caminhoDirSaida/estoque_categorias.csv"
    private val caminhoBalancete = "$caminhoDirSaida/balancete.csv"
    private val caminhoResultadoBusca = "$caminhoDirSaida/resultado_busca.csv"

    /**
     * Escreve o relatório geral de estoque em arquivo CSV.
     * @param listaEstoque Lista de produtos com suas quantidades em estoque
     */
    fun escreverEstoqueGeral(listaEstoque: List<ProdutoExibirEstoque>) {
        val arquivo = File(caminhoEstoqueGeral)

        if (!arquivo.exists()) {
            try {
                arquivo.createNewFile()
            }
            catch (e: Exception) {
                println("Exception thrown while executing infra.DataWriterCsv.escreverEstoqueGeral: ${e.message} '${caminhoEstoqueGeral}'")
                return
            }
        }

        arquivo.writeText("CODIGO,NOME,QUANTIDADE\n")
        listaEstoque.forEach {
            arquivo.appendText("${it.codigo},${it.nome},${it.quantidade}\n")
        }
    }

    /**
     * Escreve o relatório de estoque por categorias em arquivo CSV.
     * @param mapaEstoqueCategorias Mapa contendo a quantidade de produtos por categoria
     */
    fun escreverEstoqueCategorias(mapaEstoqueCategorias: Map<String, Int>) {
        val arquivo = File(caminhoEstoqueCategorias)

        if (!arquivo.exists()) {
            try {
                arquivo.createNewFile()
            }
            catch (e: Exception) {
                println("Exception thrown while executing infra.DataWriterCsv.escreverEstoqueCategorias: ${e.message} '${caminhoEstoqueCategorias}'")
                return
            }
        }

        arquivo.writeText("CATEGORIA,QUANTIDADE\n")
        arquivo.appendText("ROUPA,${mapaEstoqueCategorias["ROUPA"]}\n")
        arquivo.appendText("COLECIONAVEL,${mapaEstoqueCategorias["COLECIONAVEL"]}\n")
        arquivo.appendText("ELETRONICO,${mapaEstoqueCategorias["ELETRONICO"]}\n")
    }

    /**
     * Escreve o relatório do balancete em arquivo CSV.
     * @param balancete Objeto contendo os dados do balancete
     */
    fun escreverBalancete(balancete: Balancete) {
        val arquivo = File(caminhoBalancete)

        if (!arquivo.exists()) {
            try {
                arquivo.createNewFile()
            }
            catch (e: Exception) {
                println("Exception thrown while executing infra.DataWriterCsv.escreverBalancete: ${e.message} '${caminhoBalancete}'")
                return
            }
        }

        arquivo.writeText("COMPRAS,${String.format("%.1f", balancete.valorGasto)}\n")
        arquivo.appendText("VENDAS,${String.format("%.1f", balancete.valorRecebido)}\n")
        arquivo.appendText("BALANCETE,${String.format("%.1f", balancete.saldo)}\n")
    }

    /**
     * Escreve o relatório dos resultados de busca em arquivo CSV.
     * @param resultadoBusca Lista contendo a quantidade de produtos encontrados em cada busca
     */
    fun escreverResultadoBusca(resultadoBusca: List<Int>) {
        val arquivo = File(caminhoResultadoBusca)

        if (!arquivo.exists()) {
            try {
                arquivo.createNewFile()
            }
            catch (e: Exception) {
                println("Exception thrown while executing infra.DataWriterCsv.escreverResultadoBusca: ${e.message} '${caminhoResultadoBusca}'")
                return
            }
        }

        arquivo.writeText("BUSCAS,QUANTIDADE\n")
        resultadoBusca.forEachIndexed { i, quant ->
            arquivo.appendText("${i + 1},${quant}\n")
        }
    }

}