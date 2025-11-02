package domain

/**
 * Classe de dados utilizada para realizar buscas de produtos no sistema.
 * Contém campos opcionais que podem ser utilizados como critérios de busca
 * para diferentes tipos de produtos (Roupas, Eletrônicos e Colecionáveis).
 */
data class ProdutoBusca(
    var categoria: String?,
    var tipo: String?,
    var tamanho: String?,
    var corPri: String?,
    var corSec: String?,
    var versao: Int?,
    var anoFab: Int?,
    var matFab: String?,
    var relevancia: String?)