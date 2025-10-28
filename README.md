# Plano Saúde API

Sistema para extração de dados e gerenciamento de vendas para corretoras e corretores de planos de saúde.

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Liquibase** - Controle de versão do banco de dados
- **PostgreSQL** - Banco de dados de produção
- **H2** - Banco de dados em memória para desenvolvimento
- **Swagger/OpenAPI** - Documentação da API
- **Gradle** - Gerenciamento de dependências
- **Lombok** - Redução de boilerplate

## 📁 Arquitetura do Projeto

O projeto segue uma arquitetura em camadas bem definida:

```
com.lucasreis.planosaude/
├── aplicacao/           # Camada de Aplicação
│   ├── dto/            # Data Transfer Objects
│   └── service/        # Lógica de negócio
│
├── apresentacao/        # Camada de Apresentação (Entry Point)
│   ├── controller/     # Controllers REST
│   └── dto/            # DTOs específicos da apresentação
│
├── dominio/            # Camada de Domínio
│   ├── entity/         # Entidades JPA
│   └── repository/     # Repositórios
│
└── infraestrutura/     # Camada de Infraestrutura
    ├── config/         # Configurações (Swagger, CORS, JPA, etc)
    └── exception/      # Tratamento de exceções
```

### Descrição das Camadas

- **Aplicação**: Contém toda a lógica de negócio da aplicação. Serviços que orquestram as operações.
- **Apresentação**: Entry point da aplicação. Controllers que recebem as requisições HTTP.
- **Domínio**: Representa as entidades de negócio e repositórios para acesso aos dados.
- **Infraestrutura**: Configurações técnicas da aplicação (Kafka, Swagger, CORS, etc).

## 🔧 Pré-requisitos

- Java 21 ou superior
- Gradle 8.5 ou superior
- PostgreSQL 12+ (para produção)
