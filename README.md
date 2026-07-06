# DIO Spring Boot - Projeto Final 05: Spring AI Budgeting

## O que o projeto faz

Este projeto é uma API de orçamento com **Spring Boot** e **Spring AI**. A aplicação permite criar e consultar transações financeiras por chamadas REST e também processar comandos de voz usando IA.

O fluxo principal da IA é:

1. A pessoa usuária envia um arquivo de áudio.
2. O áudio é transcrito em texto.
3. O modelo de IA interpreta a intenção do comando.
4. A IA aciona uma ferramenta real da aplicação usando Tool Calling.
5. A aplicação cria ou consulta transações financeiras.
6. A resposta final é convertida em áudio MP3.

## Melhoria implementada

A evolução feita neste desafio foi adicionar uma nova consulta financeira para **calcular o total gasto por categoria**.

Agora a aplicação permite consultar, por REST e por IA, quanto foi gasto em uma categoria específica, como:

- `GROCERIES`, para mercado e alimentação;
- `PHARMA`, para farmácia e saúde;
- `AUTO`, para gastos com carro, moto, combustível ou manutenção.

Além disso, foram adicionadas validações simples antes de salvar uma transação:

- descrição obrigatória;
- valor maior que zero;
- categoria obrigatória.

Também foi ajustada a conversão de valores em centavos para reais na resposta da API.

## Tecnologias usadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring AI
- OpenAI API
- MySQL
- Docker Compose
- Gradle

## Como executar

Defina a chave da OpenAI:

```bash
export OPENAI_API_KEY="sua_chave_aqui"
```

Execute a aplicação:

```bash
./gradlew bootRun
```

Execute os testes:

```bash
./gradlew test
```

## Endpoints principais

### Criar uma transação

```http
POST /transactions
Content-Type: application/json
```

Exemplo de corpo:

```json
{
  "description": "Compra no mercado",
  "category": "GROCERIES",
  "amount": 8050
}
```

Resposta esperada:

```json
{
  "id": "uuid-da-transacao",
  "category": "GROCERIES",
  "description": "Compra no mercado",
  "amount": 80.50
}
```

### Listar transações por categoria

```http
GET /transactions/GROCERIES
```

### Consultar total por categoria

```http
GET /transactions/GROCERIES/total
```

Resposta esperada:

```json
{
  "category": "GROCERIES",
  "transactionCount": 1,
  "totalAmount": 80.50
}
```

### Usar o fluxo com IA e áudio

```http
POST /transactions/ai
Content-Type: multipart/form-data
```

Envie um arquivo no campo `file`.

Exemplo de comando de voz:

```text
Quanto eu gastei com mercado?
```

A IA deve interpretar a intenção, acionar a ferramenta de total por categoria e retornar a resposta em áudio.

## Arquivos alterados na evolução

- `CalculateTotalByCategoryUseCase.java`
- `CategoryTotalOutput.java`
- `CategoryTotalResponse.java`
- `ErrorResponse.java`
- `TransactionController.java`
- `Transaction.java`
- `TransactionOutput.java`
- `system-message.st`

## O que aprendi

Durante o desafio, foi possível entender como o Spring AI pode ser conectado a uma aplicação real sem misturar responsabilidades. A IA não acessa o banco diretamente. Ela interpreta o comando da pessoa usuária e usa ferramentas expostas pela aplicação, mantendo a organização em camadas.

Também foi possível reforçar conceitos de REST, persistência com JPA, validações de domínio e Tool Calling.
