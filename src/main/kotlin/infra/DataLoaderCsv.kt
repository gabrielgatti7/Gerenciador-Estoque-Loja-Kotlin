package infra

import domain.Colecionavel
import domain.Eletronico
import domain.Produto
import domain.ProdutoBusca
import domain.Roupa
import java.io.File

/**
 * Classe responsável por carregar e processar arquivos CSV contendo dados de produtos.
 * Manipula o carregamento de compras, vendas e critérios de busca a partir de arquivos CSV.
 *
 * @property caminhoDirEntrada O caminho do diretório base onde os arquivos CSV estão localizados
 */
class DataLoaderCsv (caminhoDirEntrada: String) {
    private val caminhoCompras = "$caminhoDirEntrada/compras.csv"
    private val caminhoVendas = "$caminhoDirEntrada/vendas.csv"
    private val caminhoBusca = "$caminhoDirEntrada/busca.csv"

    /**
     * Processa o arquivo CSV de compras e cria uma lista de produtos.
     * Lê detalhes dos produtos incluindo atributos específicos para Roupas, Colecionáveis e Eletrônicos.
     *
     * @return Lista de objetos Produto criados a partir dos dados do CSV
     */
    fun processarCompras() : List<Produto>{
        val produtos = mutableListOf<Produto>()
        val arquivo = File(caminhoCompras)

        if (!arquivo.exists()) {
            println("File does not exist: $caminhoCompras")
            return produtos
        }

        arquivo.useLines { linhas ->
            linhas
                .filter { it.isNotBlank() }
                .drop(1)
                .forEach { linha ->
                    val colunas = linha.split(",")
                    val codigo = colunas[0].trim().uppercase()
                    val quant = colunas[1].trim().toInt()
                    val nome = colunas[2].trim().uppercase()
                    val precoCompra = colunas[3].trim().toFloat()
                    val precoVenda = colunas[4].trim().toFloat()
                    val categoria = colunas[5].trim().uppercase()

                    if (categoria == "ROUPA"){
                        val tipo = enumValues<Roupa.TipoRoupa>().find { it.name == colunas[6].trim().uppercase() }
                        val tamanho = enumValues<Roupa.TamanhoRoupa>().find { it.name == colunas[7].trim().uppercase() }
                        val corPri = colunas[8].trim().uppercase()
                        val corSec = if (colunas[9].trim() != "-") colunas[9].trim().uppercase() else null

                        if (tipo != null && tamanho != null)
                            produtos.add(Roupa(nome, precoCompra, precoVenda, codigo, quant, tipo, tamanho, corPri, corSec))
                    }
                    else if (categoria == "COLECIONAVEL"){
                        val tipo = enumValues<Colecionavel.TipoColecionavel>().find { it.name == colunas[6].trim().uppercase() }
                        val tamanho = if (colunas[7].trim() != "-") colunas[7].trim().toFloat() else null
                        val matFab = enumValues<Colecionavel.MaterialColecionavel>().find { it.name == colunas[12].trim().uppercase() }
                        val relevancia = enumValues<Colecionavel.RelevanciaColecionavel>().find { it.name == colunas[13].trim().uppercase() }

                        if (tipo != null && matFab != null && relevancia != null)
                            produtos.add(Colecionavel(nome, precoCompra, precoVenda, codigo, quant, tipo, matFab, tamanho, relevancia))
                    }
                    else if (categoria == "ELETRONICO"){
                        val tipo = enumValues<Eletronico.TipoEletronico>().find { it.valor == colunas[6].trim().uppercase() }
                        val versao = colunas[10].trim().toInt()
                        val anoFab = colunas[11].trim().toInt()

                        if (tipo != null)
                            produtos.add(Eletronico(nome, precoCompra, precoVenda, codigo, quant, tipo, versao, anoFab))
                    }
                }
        }
        return produtos
    }

    /**
     * Processa o arquivo CSV de vendas e cria um mapa de códigos de produtos e quantidades vendidas.
     *
     * @return Mapa com códigos de produtos como chaves e quantidades vendidas como valores
     */
    fun processarVendas(): Map<String, Int> {
        val vendidos = mutableMapOf<String, Int>()
        val arquivo = File(caminhoVendas)

        if (!arquivo.exists()) {
            println("File does not exist: $caminhoVendas")
            return vendidos
        }

        arquivo.useLines { linhas ->
            linhas
                .filter { it.isNotBlank() }
                .drop(1)
                .forEach { linha ->
                    val colunas = linha.split(",")
                    val codigo = colunas[0].trim().uppercase().split("-")[1]
                    val quant = colunas[1].trim().toInt()

                    vendidos[codigo] = quant
                }
        }
        return vendidos
    }

    /**
     * Processa o arquivo CSV de critérios de busca e cria uma lista de parâmetros de busca.
     * Trata critérios de busca opcionais onde "-" indica um valor nulo.
     *
     * @return Lista de objetos ProdutoBusca contendo critérios de busca
     */
    fun processarBusca(): List<ProdutoBusca> {
        val buscas = mutableListOf<ProdutoBusca>()
        val arquivo = File(caminhoBusca)

        if (!arquivo.exists()) {
            return buscas
        }

        arquivo.useLines { linhas ->
            linhas
                .filter { it.isNotBlank() }
                .drop(1)
                .forEach { linha ->
                    val colunas = linha.split(",")
                    val categoria = if (colunas[0].trim() == "-") null else colunas[0].trim().uppercase()
                    val tipo = if (colunas[1].trim() == "-") null else colunas[1].trim().uppercase()
                    val tamanho = if (colunas[2].trim() == "-") null else colunas[2].trim().uppercase()
                    val corPri = if (colunas[3].trim() == "-") null else colunas[3].trim().uppercase()
                    val corSec = if (colunas[4].trim() == "-") null else colunas[4].trim().uppercase()
                    val versao = if (colunas[5].trim() == "-") null else colunas[5].trim().toInt()
                    val anoFab = if (colunas[6].trim() == "-") null else colunas[6].trim().toInt()
                    val matFab = if (colunas[7].trim() == "-") null else colunas[7].trim().uppercase()
                    val relevancia = if (colunas[8].trim() == "-") null else colunas[8].trim().uppercase()

                    buscas.add(ProdutoBusca(categoria, tipo, tamanho, corPri, corSec, versao, anoFab, matFab, relevancia))
                }
        }
        return buscas
    }
}