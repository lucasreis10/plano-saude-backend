# Estrutura do Projeto Plano Saúde

## 🏗️ Arquitetura em Camadas

Este projeto segue uma arquitetura em camadas bem definida, seguindo princípios de Clean Architecture e Domain-Driven Design (DDD).

## 📦 Camadas

### 1. Camada de Domínio (`dominio`)

**Responsabilidade**: Representa o núcleo do negócio, contendo as entidades e as regras de acesso aos dados.

**Pacotes**:
- `entity/`: Entidades JPA que representam as tabelas do banco de dados
- `repository/`: Interfaces de repositório para acesso aos dados

**Características**:
- Independente de frameworks
- Contém as regras de negócio fundamentais
- Entidades anotadas com JPA
- Repositórios usando Spring Data JPA

**Exemplo**:
```java
// Entidade
@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // ...
}

// Repository
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByCpf(String cpf);
}
```

### 2. Camada de Aplicação (`aplicacao`)

**Responsabilidade**: Contém a lógica de negócio da aplicação, orquestrando as operações entre diferentes entidades.

**Pacotes**:
- `service/`: Classes de serviço com lógica de negócio
- `dto/`: Data Transfer Objects para transferência de dados

**Características**:
- Orquestra as operações do domínio
- Implementa casos de uso
- Gerencia transações
- Valida regras de negócio complexas
- Não conhece detalhes de HTTP ou apresentação

**Exemplo**:
```java
@Service
@Transactional
public class ClienteService {
    private final ClienteRepository clienteRepository;
    
    public ClienteDTO criarCliente(CriarClienteRequest request) {
        // Validações de negócio
        // Lógica de criação
        // Retorno de DTO
    }
}
```

### 3. Camada de Apresentação (`apresentacao`)

**Responsabilidade**: Entry point da aplicação. Recebe requisições HTTP e retorna respostas.

**Pacotes**:
- `controller/`: Controllers REST
- `dto/`: DTOs específicos da camada de apresentação (requests/responses)

**Características**:
- Expõe endpoints REST
- Valida entrada de dados (validação de formato)
- Converte entre DTOs de apresentação e aplicação
- Trata códigos HTTP
- Documentação com Swagger

**Exemplo**:
```java
@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;
    
    @PostMapping
    public ResponseEntity<ApiResponse<ClienteDTO>> criarCliente(
            @Valid @RequestBody CriarClienteRequest request) {
        ClienteDTO cliente = clienteService.criarCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.sucesso(cliente));
    }
}
```

### 4. Camada de Infraestrutura (`infraestrutura`)

**Responsabilidade**: Contém todas as configurações técnicas e infraestrutura da aplicação.

**Pacotes**:
- `config/`: Configurações do Spring (Swagger, CORS, JPA, Kafka, etc)
- `exception/`: Tratamento global de exceções

**Características**:
- Configurações de frameworks
- Integração com serviços externos
- Configuração de mensageria
- Tratamento de exceções
- Configuração de segurança (futuramente)

**Exemplo**:
```java
@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Plano Saúde API")
                .version("1.0.0"));
    }
}
```

## 🔄 Fluxo de uma Requisição

```
1. HTTP Request
   ↓
2. Controller (Apresentação)
   - Recebe e valida entrada
   - Converte para DTO de aplicação
   ↓
3. Service (Aplicação)
   - Executa lógica de negócio
   - Valida regras complexas
   - Orquestra operações
   ↓
4. Repository (Domínio)
   - Acessa banco de dados
   - Retorna entidades
   ↓
5. Service (Aplicação)
   - Converte entidade para DTO
   ↓
6. Controller (Apresentação)
   - Monta resposta HTTP
   - Retorna JSON
   ↓
7. HTTP Response
```

## 📋 Boas Práticas

### 1. Separação de Responsabilidades
- Cada camada tem responsabilidade bem definida
- Não misture lógica de negócio com apresentação
- Não acesse repositório diretamente do controller

### 2. DTOs
- Use DTOs para transferir dados entre camadas
- Não exponha entidades JPA diretamente na API
- DTOs de request vs DTOs de response

### 3. Validações
- Validações de formato: Camada de Apresentação (`@Valid`, `@NotBlank`, etc)
- Validações de negócio: Camada de Aplicação (Service)
- Validações de integridade: Camada de Domínio (entidades)

### 4. Exceções
- Use exceções customizadas para regras de negócio
- Trate exceções globalmente na camada de infraestrutura
- Retorne mensagens claras e códigos HTTP apropriados

### 5. Transações
- Gerenciamento transacional na camada de aplicação
- Use `@Transactional` nos services

## 🎯 Vantagens desta Arquitetura

1. **Manutenibilidade**: Código organizado e fácil de encontrar
2. **Testabilidade**: Cada camada pode ser testada independentemente
3. **Escalabilidade**: Fácil adicionar novos recursos
4. **Separação de Conceitos**: Cada camada tem responsabilidade clara
5. **Independência**: Mudanças em uma camada não afetam as outras
6. **Reusabilidade**: Services podem ser reutilizados por diferentes controllers

## 📚 Referências

- Clean Architecture (Robert C. Martin)
- Domain-Driven Design (Eric Evans)
- Spring Boot Best Practices
- RESTful API Design

