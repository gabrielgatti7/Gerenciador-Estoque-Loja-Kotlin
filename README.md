# Mini-projeto Kotlin

## Descrição

Este é um mini-projeto desenvolvido em Kotlin com o objetivo de praticar os conceitos básicos da linguagem. O sistema implementa um gerenciador de estoque simples para uma loja de artigos nerds que processa informações sobre compra, venda e busca de produtos através de arquivos CSV.

## Funcionalidades

O sistema realiza as seguintes operações:

- Leitura de dados de compras e vendas de produtos a partir de arquivos CSV
- Processamento de buscas por critérios específicos
- Geração de relatórios de estoque geral e por categoria
- Cálculo de balancete financeiro (compras, vendas e saldo)
- Exportação de resultados em arquivos CSV

## Tipos de Produtos

O sistema gerencia três categorias de produtos:

- **Roupas**: camisas, moletons e acessórios
- **Eletrônicos**: videogames, jogos e portáteis
- **Colecionáveis**: livros, bonecos e outros itens

## Estrutura do Projeto

```
miniprojeto/
├── src/main/kotlin/
│   ├── domain/        # Classes de domínio (Produto, Roupa, Eletronico, Colecionavel, etc)
│   ├── infra/         # Leitura e escrita de arquivos CSV
│   ├── repository/    # Camada de persistência em memória
│   ├── service/       # Lógica de negócio
│   └── Main.kt        # Ponto de entrada da aplicação
```

## Como Executar o Projeto com Gradle e JAR

1. Gerar o arquivo JAR executando o script Gradle na raiz do projeto:
```
./gradlew jar
```

2. Após a geração do JAR, executar o arquivo conforme o exemplo abaixo:
```
java -jar build/libs/miniprojeto.jar <pasta_entrada> <pasta_saida>
```

Onde:
- `<pasta_entrada>` é o diretório contendo os arquivos CSV de entrada: compras.csv, vendas.csv, busca.csv (opcional)
- `<pasta_saida>` é o diretório onde serão gerados os arquivos CSV de saída: estoque_geral.csv, estoque_categorias.csv, balancete.csv, resultado_busca.csv (gerado apenas se houver arquivo busca.csv)