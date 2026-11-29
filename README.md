# Baozi Store API

API REST para uma loja fictícia, desenvolvida como projeto de estudo com Java e Spring Boot. A aplicação permite gerenciar clientes, produtos, estoque e pedidos, utilizando uma estrutura em camadas inspirada na arquitetura MVC do Spring.

## Funcionalidades

- Cadastro, consulta e exclusão de clientes.
- Cadastro, consulta e remoção lógica de produtos.
- Consulta e movimentação de estoque.
- Criação, consulta e exclusão de pedidos.
- Persistência dos dados em MySQL com Spring Data JPA.
- Validação de quantidade e disponibilidade ao movimentar o estoque.

> A remoção de produtos é lógica: o registro permanece no banco, mas o estoque é zerado e o produto é desativado.

## Tecnologias

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- MySQL
- Maven
- Postman para testes manuais das rotas

## Organização da aplicação

O projeto separa as responsabilidades em camadas:

- **Controllers:** recebem as requisições HTTP e expõem as rotas da API.
- **Services:** concentram as regras de negócio.
- **Repositories:** realizam o acesso aos dados com Spring Data JPA.
- **Models:** representam clientes, produtos e pedidos.
- **Exceptions:** incluem exceções relacionadas a regras de negócio e estoque insuficiente.

## Pré-requisitos

- Java 21
- MySQL
- Git

## Como executar

1. Clone o repositório e entre na pasta do projeto.
2. Crie um banco de dados MySQL para a aplicação.
3. Configure localmente as variáveis de ambiente de conexão com o banco, conforme esperado pela configuração do projeto. Não compartilhe nem versione credenciais.
4. Inicie a aplicação com o Maven Wrapper:

```bash
./mvnw spring-boot:run