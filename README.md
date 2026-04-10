# Tabela FIPE (CLI em Spring Boot)

Projeto de linha de comando que consulta a API pública da Tabela FIPE (Parallelum) para listar marcas, modelos, anos e valores de veículos.

## Visão Geral

- Interface interativa em console.
- Consulta marcas, filtra e lista modelos, consulta anos e detalha valores.
- Implementado em Spring Boot com Jackson para desserialização de JSON.

## Requisitos

- Java 17+
- Maven (o projeto inclui Maven Wrapper)

## Como Executar

Windows (PowerShell):
```bash
.\mvnw.cmd spring-boot:run
```

macOS/Linux:
```bash
./mvnw spring-boot:run
```

Compilar sem testes:
```bash
.\mvnw.cmd -DskipTests compile
```

Rodar testes:
```bash
.\mvnw.cmd test
```

## Fluxo de Uso

1. Escolha o tipo de veículo: Carro, Moto ou Caminhão.
2. O app consulta e exibe as marcas ordenadas por nome.
3. Informe o código da marca.
4. O app consulta os modelos e exibe ordenado por nome; é possível filtrar por parte do nome.
5. Informe o código do modelo.
6. O app consulta os anos disponíveis e exibe ordenado.
7. Para cada ano, o app consulta e lista os detalhes (valor, marca, modelo, ano, combustível).

## Principais Classes

- Entrada/execução:
  - [TabelaFipeApplication.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/TabelaFipeApplication.java)
  - [principal.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/Principal/principal.java)
- Modelos (mapeamento do JSON):
  - [Dados.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/Model/Dados.java) — par genérico `codigo` e `nome`.
  - [Modelos.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/Model/Modelos.java) — wrapper com lista `modelos` retornada por `/modelos`.
  - [Veiculo.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/Model/Veiculo.java) — detalhes do veículo (`Valor`, `Marca`, `Modelo`, `AnoModelo`, `Combustivel`).
- Serviços:
  - [ConsumoApi.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/Service/ConsumoApi.java) — cliente HTTP.
  - [ConverteDados.java](file:///c:/Users/DELL/Desktop/Alura%20-%20Next.js%20%26%20TailwindCSS/Carreira%20JAVA/07.1%20-%20Desafio%20TabelaFipe/TabelaFipe/src/main/java/br/com/alura/TabelaFipe/Service/ConverteDados.java) — desserializa JSON para objetos e listas.

## Endpoints Utilizados

- `/{tipo}/marcas` → lista de `Dados` (marcas).
- `/{tipo}/marcas/{codigoMarca}/modelos` → objeto `Modelos` com a lista `modelos`.
- `/{tipo}/marcas/{codigoMarca}/modelos/{codigoModelo}/anos` → lista de `Dados` (anos).
- `/{tipo}/marcas/{codigoMarca}/modelos/{codigoModelo}/anos/{codigoAno}` → `Veiculo` com detalhes.

Onde `{tipo}` ∈ {`carros`, `motos`, `caminhoes`} e a base é `https://parallelum.com.br/fipe/api/v1`.

## Observações Importantes

- O retorno de `/modelos` é um objeto com a propriedade `modelos`; por isso utilizamos `ConverteDados.obterDados(..., Modelos.class)` em vez de `obterLista`.
- As demais listas (`/marcas`, `/anos`) são arrays JSON, então usamos `ConverteDados.obterLista` com `Dados.class`.
- As saídas no console são ordenadas por nome para facilitar a navegação.

## Estrutura de Pastas

```
src/main/java/br/com/alura/TabelaFipe/
├─ Model/       # Registros de dados (Dados, Modelos, Veiculo)
├─ Service/     # Consumo de API e conversão JSON
├─ Principal/   # Fluxo interativo de console
└─ TabelaFipeApplication.java
```

## Exemplo de Execução

```
-- Menu --
1 - Carro
2 - Moto
3 - Caminhão
4 - Sair

Digite a opção desejada:
```

Após selecionar, informe códigos conforme o fluxo para listar modelos, anos e valores.

