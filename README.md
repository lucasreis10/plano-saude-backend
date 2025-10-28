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

## 📦 Instalação

1. Clone o repositório:
```bash
git clone <url-do-repositorio>
cd plano-saude
```

2. Execute o build:
```bash
./gradlew build
```

3. Execute a aplicação:
```bash
./gradlew bootRun
```

Por padrão, a aplicação será executada em modo de desenvolvimento (profile `dev`) com banco H2 em memória.

## 🏃 Executando

### Modo Desenvolvimento (H2)
```bash
./gradlew bootRun
```

A aplicação estará disponível em: `http://localhost:8080/api`

Console H2: `http://localhost:8080/api/h2-console`
- URL: `jdbc:h2:mem:planosaude`
- Username: `sa`
- Password: (vazio)

### Modo Produção (PostgreSQL)
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

Configure as variáveis de ambiente:
```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/planosaude
export DATABASE_USERNAME=seu_usuario
export DATABASE_PASSWORD=sua_senha
```

## 📚 Documentação da API

Após iniciar a aplicação, acesse a documentação Swagger:

```
http://localhost:8080/api/swagger-ui.html
```

## 🗄️ Banco de Dados

### Liquibase

O projeto utiliza Liquibase para controle de versão do banco de dados. Os changelogs estão em:
```
src/main/resources/db/changelog/
```

Para adicionar novas migrações:
1. Crie um novo arquivo XML em `src/main/resources/db/changelog/changes/`
2. Adicione o include no arquivo `db.changelog-master.xml`

### Criando Migration Manual

```bash
./gradlew update
```

## 🧪 Testes

Execute os testes com:
```bash
./gradlew test
```

## 📝 Profiles

- **dev**: Desenvolvimento com H2 em memória
- **prod**: Produção com PostgreSQL

Para alternar entre profiles, modifique a propriedade no `application.properties`:
```properties
spring.profiles.active=dev
```

Ou via linha de comando:
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

## 🔌 Endpoints Principais

### Clientes

- `POST /api/clientes` - Criar novo cliente
- `GET /api/clientes` - Listar todos os clientes
- `GET /api/clientes/{id}` - Buscar cliente por ID
- `GET /api/clientes/cpf/{cpf}` - Buscar cliente por CPF
- `GET /api/clientes/buscar?nome={nome}` - Buscar clientes por nome
- `GET /api/clientes/status/{status}` - Listar clientes por status
- `PUT /api/clientes/{id}` - Atualizar cliente
- `PATCH /api/clientes/{id}/status` - Atualizar status do cliente
- `DELETE /api/clientes/{id}` - Deletar cliente

## 🤝 Contribuindo

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença Apache 2.0.

## 🏢 Multi-Tenancy

O sistema suporta **multi-tenancy**, permitindo que múltiplas corretoras/organizações usem a aplicação de forma isolada.

**Entidade Tenant** implementada com:
- ✅ ID auto-incremento e UUID único
- ✅ CRUD completo (13 endpoints)
- ✅ Status (ATIVO, INATIVO, SUSPENSO, CANCELADO)
- ✅ Validações de CNPJ e email únicos
- ✅ Soft delete e hard delete
- ✅ Busca por ID, UUID, CNPJ ou nome

**Documentação**: Ver [MULTI_TENANCY.md](MULTI_TENANCY.md) para detalhes completos.

## ✨ Funcionalidades Futuras

- [ ] Adicionar tenant_id nas entidades relacionadas
- [ ] Implementar filtro automático de tenant
- [ ] Integração com sistemas de planos de saúde
- [ ] Extração automática de dados de múltiplas fontes
- [ ] Dashboard de métricas e KPIs
- [ ] Sistema de notificações
- [ ] Geração de relatórios
- [ ] Integração com CRM
- [ ] Sistema de cotações automáticas
- [ ] Comparador de planos

