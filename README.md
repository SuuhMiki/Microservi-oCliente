# Microserviço de Clientes

Microserviço completo para gerenciamento de clientes desenvolvido com Spring Boot.

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Validation
- H2 Database
- Lombok
- ModelMapper
- Swagger/OpenAPI 3
- Maven

## 📋 Funcionalidades

### Operações CRUD Completas

- ✅ Criar cliente
- ✅ Listar todos os clientes
- ✅ Buscar cliente por ID
- ✅ Atualizar cliente
- ✅ Deletar cliente

### Funcionalidades Avançadas

- ✅ Buscar cliente por CPF
- ✅ Buscar clientes por nome (busca parcial)
- ✅ Buscar clientes por cidade
- ✅ Buscar clientes por estado
- ✅ Listar apenas clientes ativos
- ✅ Ativar/Inativar cliente (soft delete)

### Recursos Técnicos

- ✅ Validações robustas de dados
- ✅ Tratamento global de exceções
- ✅ Documentação automática com Swagger
- ✅ Logging estruturado
- ✅ DTOs para separação de camadas
- ✅ Timestamps automáticos (criação e atualização)
- ✅ Dados de exemplo pré-carregados

## 🛠️ Como Executar

### Pré-requisitos

- Java 17 ou superior
- Maven 3.6 ou superior

### Executar o projeto

```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 📚 Documentação da API

Após iniciar a aplicação, acesse:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs
- **Console H2**: http://localhost:8080/h2-console
  - URL: `jdbc:h2:mem:clientedb`
  - Usuário: `sa`
  - Senha: (vazio)

## 🔌 Endpoints da API

### Base URL: `/api/clientes`

| Método | Endpoint              | Descrição                    |
| ------ | --------------------- | ---------------------------- |
| GET    | `/`                   | Lista todos os clientes      |
| GET    | `/{id}`               | Busca cliente por ID         |
| GET    | `/cpf/{cpf}`          | Busca cliente por CPF        |
| GET    | `/buscar?nome={nome}` | Busca clientes por nome      |
| GET    | `/cidade/{cidade}`    | Busca clientes por cidade    |
| GET    | `/estado/{estado}`    | Busca clientes por estado    |
| GET    | `/ativos`             | Lista apenas clientes ativos |
| POST   | `/`                   | Cria novo cliente            |
| PUT    | `/{id}`               | Atualiza cliente existente   |
| DELETE | `/{id}`               | Deleta cliente               |
| PATCH  | `/{id}/inativar`      | Inativa cliente              |
| PATCH  | `/{id}/ativar`        | Ativa cliente                |

## 📝 Exemplo de Requisição

### Criar Cliente (POST)

```json
{
  "nome": "João Silva",
  "cpf": "12345678901",
  "email": "joao.silva@email.com",
  "telefone": "11987654321",
  "endereco": "Rua das Flores, 123",
  "cidade": "São Paulo",
  "estado": "SP",
  "cep": "01234567"
}
```

### Resposta

```json
{
  "id": 1,
  "nome": "João Silva",
  "cpf": "12345678901",
  "email": "joao.silva@email.com",
  "telefone": "11987654321",
  "endereco": "Rua das Flores, 123",
  "cidade": "São Paulo",
  "estado": "SP",
  "cep": "01234567",
  "ativo": true,
  "dataCadastro": "2024-01-10T10:30:00",
  "dataAtualizacao": "2024-01-10T10:30:00"
}
```

## 🔒 Validações

- **Nome**: 3-100 caracteres, obrigatório
- **CPF**: 11 dígitos, único, obrigatório
- **Email**: formato válido, único, obrigatório
- **Telefone**: 10-11 dígitos, obrigatório
- **Endereço**: máximo 200 caracteres, obrigatório
- **Cidade**: máximo 100 caracteres, obrigatório
- **Estado**: 2 caracteres (UF), obrigatório
- **CEP**: 8 dígitos, obrigatório

## 🎯 Arquitetura

```
src/main/java/com/microservico/cliente/
├── config/             # Configurações (Swagger, ModelMapper)
├── controller/         # Controllers REST
├── dto/               # Data Transfer Objects
├── exception/         # Exceções customizadas e handlers
├── model/             # Entidades JPA
├── repository/        # Repositories Spring Data
├── service/           # Lógica de negócio
└── ClienteServiceApplication.java
```

## 📊 Dados de Exemplo

A aplicação já vem com 5 clientes pré-cadastrados para testes. Você pode visualizá-los acessando o endpoint GET `/api/clientes` ou através do Swagger.

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para abrir issues ou enviar pull requests.

## 📄 Licença

Este projeto está sob a licença Apache 2.0.
