# Exemplos de Uso da API

Este documento contém exemplos de requisições para testar a API do Plano Saúde.

## Configuração Base

```
URL Base: http://localhost:8080/api
Content-Type: application/json
```

## Endpoints de Clientes

### 1. Criar Cliente

```bash
POST /api/clientes
```

**Request Body**:
```json
{
  "nome": "João da Silva",
  "cpf": "12345678901",
  "email": "joao.silva@email.com",
  "telefone": "11999999999",
  "dataNascimento": "1990-01-15",
  "cidade": "São Paulo",
  "estado": "SP",
  "observacoes": "Cliente interessado em plano familiar"
}
```

**cURL**:
```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João da Silva",
    "cpf": "12345678901",
    "email": "joao.silva@email.com",
    "telefone": "11999999999",
    "dataNascimento": "1990-01-15",
    "cidade": "São Paulo",
    "estado": "SP",
    "observacoes": "Cliente interessado em plano familiar"
  }'
```

**Response (201 Created)**:
```json
{
  "sucesso": true,
  "mensagem": "Cliente criado com sucesso",
  "dados": {
    "id": 1,
    "nome": "João da Silva",
    "cpf": "12345678901",
    "email": "joao.silva@email.com",
    "telefone": "11999999999",
    "dataNascimento": "1990-01-15",
    "cidade": "São Paulo",
    "estado": "SP",
    "status": "LEAD",
    "observacoes": "Cliente interessado em plano familiar",
    "criadoEm": "2025-10-21T09:30:00",
    "atualizadoEm": "2025-10-21T09:30:00"
  }
}
```

### 2. Listar Todos os Clientes

```bash
GET /api/clientes
```

**cURL**:
```bash
curl -X GET http://localhost:8080/api/clientes
```

**Response (200 OK)**:
```json
{
  "sucesso": true,
  "mensagem": "Operação realizada com sucesso",
  "dados": [
    {
      "id": 1,
      "nome": "João da Silva",
      "cpf": "12345678901",
      "email": "joao.silva@email.com",
      "telefone": "11999999999",
      "dataNascimento": "1990-01-15",
      "cidade": "São Paulo",
      "estado": "SP",
      "status": "LEAD",
      "observacoes": "Cliente interessado em plano familiar",
      "criadoEm": "2025-10-21T09:30:00",
      "atualizadoEm": "2025-10-21T09:30:00"
    }
  ]
}
```

### 3. Buscar Cliente por ID

```bash
GET /api/clientes/{id}
```

**cURL**:
```bash
curl -X GET http://localhost:8080/api/clientes/1
```

### 4. Buscar Cliente por CPF

```bash
GET /api/clientes/cpf/{cpf}
```

**cURL**:
```bash
curl -X GET http://localhost:8080/api/clientes/cpf/12345678901
```

### 5. Buscar Clientes por Nome

```bash
GET /api/clientes/buscar?nome={nome}
```

**cURL**:
```bash
curl -X GET "http://localhost:8080/api/clientes/buscar?nome=João"
```

### 6. Listar Clientes por Status

```bash
GET /api/clientes/status/{status}
```

Status disponíveis: `LEAD`, `PROSPECTADO`, `CONVERTIDO`, `INATIVO`

**cURL**:
```bash
curl -X GET http://localhost:8080/api/clientes/status/LEAD
```

### 7. Atualizar Cliente

```bash
PUT /api/clientes/{id}
```

**Request Body**:
```json
{
  "nome": "João da Silva Junior",
  "telefone": "11988888888",
  "cidade": "Campinas",
  "estado": "SP",
  "observacoes": "Cliente convertido - plano empresarial"
}
```

**cURL**:
```bash
curl -X PUT http://localhost:8080/api/clientes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João da Silva Junior",
    "telefone": "11988888888",
    "cidade": "Campinas",
    "estado": "SP",
    "observacoes": "Cliente convertido - plano empresarial"
  }'
```

### 8. Atualizar Status do Cliente

```bash
PATCH /api/clientes/{id}/status?status={status}
```

**cURL**:
```bash
curl -X PATCH "http://localhost:8080/api/clientes/1/status?status=CONVERTIDO"
```

### 9. Deletar Cliente

```bash
DELETE /api/clientes/{id}
```

**cURL**:
```bash
curl -X DELETE http://localhost:8080/api/clientes/1
```

## Status dos Clientes

- **LEAD**: Cliente que demonstrou interesse inicial
- **PROSPECTADO**: Cliente em processo de negociação
- **CONVERTIDO**: Cliente que fechou contrato
- **INATIVO**: Cliente que não tem mais interesse

## Códigos de Resposta HTTP

- **200 OK**: Requisição bem-sucedida
- **201 Created**: Recurso criado com sucesso
- **400 Bad Request**: Dados inválidos ou regra de negócio violada
- **404 Not Found**: Recurso não encontrado
- **500 Internal Server Error**: Erro interno do servidor

## Exemplos de Erros

### Erro de Validação (400)

```json
{
  "timestamp": "2025-10-21T09:30:00",
  "status": 400,
  "error": "Erro de validação",
  "erros": {
    "cpf": "CPF deve conter 11 dígitos",
    "email": "Email deve ser válido"
  }
}
```

### Erro de Negócio (400)

```json
{
  "timestamp": "2025-10-21T09:30:00",
  "status": 400,
  "error": "Regra de negócio violada",
  "message": "Já existe um cliente cadastrado com este CPF",
  "path": "uri=/api/clientes"
}
```

### Recurso Não Encontrado (404)

```json
{
  "timestamp": "2025-10-21T09:30:00",
  "status": 404,
  "error": "Recurso não encontrado",
  "message": "Cliente não encontrado com ID: 999",
  "path": "uri=/api/clientes/999"
}
```

## Testando com Postman

1. Importe a collection criando um novo workspace
2. Configure a variável de ambiente `baseUrl` como `http://localhost:8080/api`
3. Execute os requests na ordem sugerida

## Testando com Swagger UI

Acesse: `http://localhost:8080/api/swagger-ui.html`

A interface do Swagger permite testar todos os endpoints diretamente no navegador.

