import domain.Balancete
import infra.DataLoaderCsv
import infra.DataWriterCsv
import service.ProdutoService
import java.io.File

fun main(args: Array<String>) {
    val dirEntrada = File(args[0])
    if (!dirEntrada.exists()) {
        println("Input directory does not exist: ${dirEntrada.canonicalPath}")
        return
    }

    val dirSaida = File(args[1])
    if (!dirSaida.exists()) {
        val criado = dirSaida.mkdir()
        if (!criado) {
            println("Failed to create output directory: " + dirSaida.absolutePath)
            return
        }
    }

    val balancete = Balancete()
    val repository = repository.ProdutoRepositoryInMemory()
    val service = ProdutoService(repository)
    val dataLoader = DataLoaderCsv(args[0])
    val dataWriter = DataWriterCsv(args[1])

    val produtosComprados = dataLoader.processarCompras()
    for (p in produtosComprados){
        service.comprarProduto(p)
        balancete.adicionarValorGasto(p.precoCompra * p.quantidade)
    }

    val produtosVendidos = dataLoader.processarVendas()
    for (p in produtosVendidos){
        service.venderProduto(p.key, p.value)
        balancete.adicionarValorRecebido(repository.obter(p.key)?.precoVenda?.times(p.value) ?: 0f)
    }

    val produtosBusca = dataLoader.processarBusca()
    val resultadoBusca = mutableListOf<Int>()
    for (p in produtosBusca){
        resultadoBusca.add(service.obterQuantidadeBusca(p))
    }

    dataWriter.escreverEstoqueGeral(repository.listarEstoque())
    dataWriter.escreverEstoqueCategorias(service.obterEstoqueCategorias())
    dataWriter.escreverBalancete(balancete)
    if (produtosBusca.isNotEmpty()) {
        dataWriter.escreverResultadoBusca(resultadoBusca)
    }
}