# OpenBank API

API RESTful de um sistema bancario digital, desenvolvida com **Spring Boot 4** e **Java 26**. O projeto simula operacoes bancarias basicas com gerenciamento de clientes, agencias e transacoes.

---

## Sobre o Projeto

O **OpenBank** e uma API REST que implementa um CRUD completo de clientes bancarios. O projeto foi construido seguindo a arquitetura em camadas (Controller -> Service -> Repository) e serve como base para um sistema bancario digital.

Atualmente, os dados sao armazenados em memoria (lista estatica) para fins de desenvolvimento e aprendizado, com a estrutura preparada para integracao futura com banco de dados.

---

## Tecnologias Utilizadas

| Tecnologia | Versao | Descricao |
|---|---|---|
| **Java** | 26 | Linguagem de programacao |
| **Spring Boot** | 4.0.5 | Framework principal |
| **Spring Web MVC** | - | Modulo para construcao da API REST |
| **Lombok** | - | Reducao de codigo boilerplate (getters, setters, builders) |
| **SpringDoc OpenAPI** | 3.0.2 | Documentacao automatica da API (Swagger UI) |
| **Maven** | - | Gerenciador de dependencias e build |

---

## Arquitetura do Projeto

O projeto segue o padrao de **arquitetura em camadas**:

```
src/main/java/dev/bank/openbank/
|
|-- OpenbankApplication.java           # Classe principal (entry point)
|
|-- controller/
|   |-- CustomerController.java        # Endpoints REST do cliente
|
|-- service/
|   |-- CustomerService.java           # Regras de negocio e logica
|
|-- database/
|   |-- model/
|   |   |-- CustomerEntity.java        # Modelo de dados do cliente
|   |   |-- AgencyEntity.java          # Modelo de dados da agencia
|   |   |-- TransactionEntity.java     # Modelo de dados da transacao
|   |
|   |-- repository/
|       |-- CustomerRepository.java    # Camada de acesso a dados
|
|-- exception/
    |-- GlobalExceptionHandler.java    # Tratamento global de erros
```

### Fluxo de uma Requisicao

```
Cliente HTTP -> Controller -> Service -> Repository (em memoria)
                    |
                    v
             Resposta JSON
```

---

## Modelo de Dados

### CustomerEntity (Cliente)

| Campo | Tipo | Descricao |
|---|---|---|
| `id` | Integer | Identificador unico do cliente |
| `role` | Character | Tipo do usuario (ex: 'C' = Customer) |
| `active` | boolean | Indica se a conta esta ativa |
| `agencyId` | String | Codigo da agencia vinculada |
| `accountId` | String | Numero da conta bancaria |
| `balance` | BigDecimal | Saldo da conta |
| `name` | String | Primeiro nome |
| `lastName` | String | Sobrenome |
| `cpf` | String | CPF do cliente |
| `rg` | String | RG do cliente |
| `country` | String | Pais |
| `state` | String | Estado (UF) |
| `city` | String | Cidade |
| `district` | String | Bairro |
| `address` | String | Endereco |
| `residenceNumber` | String | Numero da residencia |
| `cep` | String | CEP |
| `phone` | String | Telefone fixo |
| `cellphone` | String | Celular |
| `email` | String | E-mail |
| `createdAt` | LocalDateTime | Data de criacao do registro |
| `updatedAt` | LocalDateTime | Data da ultima atualizacao |
| `lastLogin` | LocalDateTime | Data do ultimo login |

### AgencyEntity (Agencia)

| Campo | Tipo | Descricao |
|---|---|---|
| `id` | int | Identificador unico da agencia |
| `name` | String | Nome da agencia |
| `code` | String | Codigo da agencia |
| `digit` | String | Digito verificador |
| `country` | String | Pais |
| `state` | String | Estado |
| `city` | String | Cidade |
| `district` | String | Bairro |
| `address` | String | Endereco |
| `residenceNumber` | String | Numero |
| `cep` | String | CEP |
| `phone` | String | Telefone |
| `email` | String | E-mail |
| `createdAt` | LocalDateTime | Data de criacao |
| `updatedAt` | LocalDateTime | Data de atualizacao |

### TransactionEntity (Transacao)

| Campo | Tipo | Descricao |
|---|---|---|
| `id` | int | Identificador unico da transacao |
| `customerOriginId` | String | ID do cliente de origem |
| `customerDestinationId` | String | ID do cliente de destino |
| `amount` | BigDecimal | Valor da transacao |
| `createdAt` | LocalDateTime | Data de criacao |
| `updatedAt` | LocalDateTime | Data de atualizacao |
| `processedAt` | LocalDateTime | Data de processamento |

---

## Endpoints da API

Base URL: `http://localhost:8082/api/v1`

### Customers

| Metodo | Endpoint | Descricao | Status Code |
|---|---|---|---|
| `GET` | `/customers` | Lista todos os clientes | `200 OK` |
| `GET` | `/customers/{id}` | Busca um cliente por ID | `200 OK` |
| `POST` | `/customers` | Cria um novo cliente | `201 Created` |
| `PUT` | `/customers/{id}` | Atualiza um cliente por ID | `200 OK` |
| `DELETE` | `/customers/{id}` | Remove um cliente por ID | `204 No Content` |

### Exemplos de Requisicoes

#### Criar um cliente (POST)

```bash
curl -X POST http://localhost:8082/api/v1/customers \
  -H "Content-Type: application/json" \
  -d '{
    "role": "C",
    "active": true,
    "agencyId": "0001",
    "accountId": "999999-1",
    "balance": 500.00,
    "name": "Lucas",
    "lastName": "Ferreira",
    "cpf": "99988877766",
    "rg": "MG9999999",
    "country": "Brazil",
    "state": "MG",
    "city": "Belo Horizonte",
    "district": "Savassi",
    "address": "Rua Pernambuco",
    "residenceNumber": "100",
    "cep": "30130-000",
    "phone": "3130000000",
    "cellphone": "31999990000",
    "email": "lucas.ferreira@email.com"
  }'
```

#### Buscar todos os clientes (GET)

```bash
curl http://localhost:8082/api/v1/customers
```

#### Buscar cliente por ID (GET)

```bash
curl http://localhost:8082/api/v1/customers/1
```

#### Atualizar cliente (PUT)

```bash
curl -X PUT http://localhost:8082/api/v1/customers/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Joao",
    "lastName": "Silva Atualizado",
    "email": "joao.novo@email.com"
  }'
```

#### Deletar cliente (DELETE)

```bash
curl -X DELETE http://localhost:8082/api/v1/customers/1
```

---

## Tratamento de Erros

A API possui um tratamento global de excecoes (`GlobalExceptionHandler`) que retorna respostas padronizadas em caso de erro.

### Exemplo de resposta de erro (JSON malformado)

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request - Erro na leitura do JSON",
  "message": "descricao detalhada do erro"
}
```

---

## Documentacao Interativa (Swagger)

O projeto utiliza o **SpringDoc OpenAPI** para gerar documentacao automatica da API. Apos iniciar a aplicacao, acesse:

- **Swagger UI:** [http://localhost:8082/swagger-ui/index.html](http://localhost:8082/swagger-ui/index.html)
- **OpenAPI JSON:** [http://localhost:8082/v3/api-docs](http://localhost:8082/v3/api-docs)

---

## Como Executar

### Pre-requisitos

- **Java 26** ou superior instalado
- **Maven** instalado (ou use o wrapper `mvnw` incluso no projeto)

### Passos

1. **Clone o repositorio:**

```bash
git clone https://github.com/seu-usuario/openbank.git
cd openbank
```

2. **Execute a aplicacao:**

```bash
# Com Maven instalado
mvn spring-boot:run

# Ou com o wrapper do Maven (Linux/Mac)
./mvnw spring-boot:run

# Ou com o wrapper do Maven (Windows)
mvnw.cmd spring-boot:run
```

3. **Acesse a API:**

A aplicacao estara disponivel em `http://localhost:8082`.

4. **Acesse o Swagger UI:**

Abra no navegador: `http://localhost:8082/swagger-ui/index.html`

---

## Dados Pre-carregados

A aplicacao inicia com 5 clientes pre-cadastrados em memoria para facilitar os testes:

| ID | Nome | Agencia | Conta | Saldo | Estado | Status |
|---|---|---|---|---|---|---|
| 1 | Joao Silva | 0001 | 123456-1 | R$ 1.500,50 | AL | Ativo |
| 2 | Maria Souza | 0001 | 123456-2 | R$ 250,75 | SP | Ativo |
| 3 | Carlos Oliveira | 0002 | 223456-3 | R$ 9.800,00 | RJ | Ativo |
| 4 | Ana Costa | 0002 | 223456-4 | R$ 0,00 | BA | Inativo |
| 5 | Pedro Santos | 0003 | 323456-5 | R$ 120,30 | PE | Ativo |

> **Nota:** Os dados sao armazenados em memoria. Toda vez que a aplicacao for reiniciada, os dados voltam ao estado inicial.

---

## Configuracao

O arquivo `application.properties` contem as configuracoes da aplicacao:

```properties
spring.application.name=openbank
server.port=8082
```

Para alterar a porta, modifique o valor de `server.port`.

---

## Proximos Passos

- [ ] Integracao com banco de dados (PostgreSQL/MySQL) usando Spring Data JPA
- [ ] Implementacao do CRUD de agencias (`AgencyController`)
- [ ] Implementacao do CRUD de transacoes (`TransactionController`)
- [ ] Validacao de campos com Bean Validation (`@Valid`, `@NotNull`, `@Email`, etc.)
- [ ] Autenticacao e autorizacao com Spring Security
- [ ] Testes unitarios e de integracao
- [ ] Containerizacao com Docker
