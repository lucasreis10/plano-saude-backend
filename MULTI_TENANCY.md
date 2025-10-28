# Multi-Tenancy - Plano Saúde API

## 📋 Visão Geral

Este sistema foi projetado para suportar **multi-tenancy**, permitindo que múltiplas corretoras/organizações usem a mesma aplicação de forma isolada e segura.

## 🏢 O que é um Tenant?

Um **Tenant** representa uma corretora ou organização no sistema. Cada tenant:
- Possui um ID único (auto-incremento)
- Possui um UUID único (identificador global)
- Tem seus próprios dados isolados
- Pode ter status diferente (ATIVO, INATIVO, SUSPENSO, CANCELADO)

## 🗄️ Estrutura da Entidade Tenant

### Campos Principais

| Campo | Tipo | Descrição | Obrigatório | Único |
|-------|------|-----------|-------------|-------|
| id | Long | ID interno auto-incremento | Sim | Sim |
| uuid | UUID | Identificador universal único | Sim | Sim |
| nome | String | Nome fantasia da corretora | Sim | Não |
| razaoSocial | String | Razão social da empresa | Não | Não |
| cnpj | String | CNPJ (14 dígitos) | Sim | Sim |
| email | String | Email de contato | Não | Sim |
| telefone | String | Telefone (10-11 dígitos) | Não | Não |
| endereco | String | Endereço completo | Não | Não |
| cidade | String | Cidade | Não | Não |
| estado | String | UF (2 letras) | Não | Não |
| cep | String | CEP (8 dígitos) | Não | Não |
| status | Enum | Status do tenant | Sim | Não |
| dataContratacao | DateTime | Data de contratação | Não | Não |
| observacoes | Text | Observações gerais | Não | Não |

### Status do Tenant

```java
public enum StatusTenant {
    ATIVO,      // Tenant ativo e operacional
    INATIVO,    // Tenant temporariamente inativo
    SUSPENSO,   // Tenant suspenso (falta de pagamento ou violação)
    CANCELADO   // Tenant cancelado permanentemente
}
```

## 🔑 UUID vs ID

### Por que usar UUID e ID?

1. **ID (Long)**:
   - Usado internamente no sistema
   - Mais eficiente para queries e joins
   - Auto-incremento
   - Menor tamanho em bytes

2. **UUID**:
   - Usado para APIs públicas e integrações
   - Seguro (não expõe quantidade de registros)
   - Universalmente único (mesmo entre ambientes diferentes)
   - Pode ser gerado no cliente

### Quando usar cada um?

- **Use ID**: Para queries internas, relacionamentos entre tabelas
- **Use UUID**: Para APIs REST, URLs públicas, integrações externas

**Exemplo**:
```
❌ GET /api/tenants/1  (expõe que há apenas 1 tenant)
✅ GET /api/tenants/uuid/550e8400-e29b-41d4-a716-446655440000
```

## 📡 Endpoints da API

### Criar Tenant

```bash
POST /api/tenants
Content-Type: application/json

{
  "nome": "Corretora Saúde Plus",
  "razaoSocial": "Corretora Saúde Plus Ltda",
  "cnpj": "12345678000190",
  "email": "contato@saudeplus.com",
  "telefone": "11999999999",
  "endereco": "Rua das Flores, 123",
  "cidade": "São Paulo",
  "estado": "SP",
  "cep": "01234567"
}
```

**Response**:
```json
{
  "sucesso": true,
  "mensagem": "Tenant criado com sucesso",
  "dados": {
    "id": 1,
    "uuid": "550e8400-e29b-41d4-a716-446655440000",
    "nome": "Corretora Saúde Plus",
    "cnpj": "12345678000190",
    "status": "ATIVO",
    "criadoEm": "2025-10-21T15:30:00"
  }
}
```

### Listar Tenants

```bash
# Todos os tenants
GET /api/tenants

# Apenas ativos
GET /api/tenants/ativos

# Por status
GET /api/tenants/status/ATIVO
```

### Buscar Tenant

```bash
# Por ID
GET /api/tenants/1

# Por UUID (recomendado para APIs públicas)
GET /api/tenants/uuid/550e8400-e29b-41d4-a716-446655440000

# Por CNPJ
GET /api/tenants/cnpj/12345678000190

# Por nome
GET /api/tenants/buscar?nome=Saúde Plus
```

### Atualizar Status

```bash
# Por ID
PATCH /api/tenants/1/status?status=SUSPENSO

# Por UUID
PATCH /api/tenants/uuid/550e8400-e29b-41d4-a716-446655440000/status?status=SUSPENSO
```

### Deletar Tenant

```bash
# Soft delete (muda status para CANCELADO)
DELETE /api/tenants/1

# Hard delete (permanente - usar com CAUTELA)
DELETE /api/tenants/1/permanente
```

## 🔒 Próximos Passos para Multi-Tenancy Completo

### 1. Adicionar tenant_id nas outras entidades

```java
@Entity
public class Cliente {
    // ... outros campos
    
    @ManyToOne
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;
}
```

### 2. Implementar Filtro de Tenant

Criar um filtro que automaticamente adiciona a condição de tenant em todas as queries:

```java
@Component
public class TenantFilter implements Filter {
    
    @Autowired
    private TenantContext tenantContext;
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                         FilterChain chain) {
        // Extrair tenant do header/token
        String tenantId = extractTenantId(request);
        tenantContext.setCurrentTenant(tenantId);
        
        try {
            chain.doFilter(request, response);
        } finally {
            tenantContext.clear();
        }
    }
}
```

### 3. Implementar TenantContext

```java
@Component
public class TenantContext {
    private static final ThreadLocal<String> currentTenant = new ThreadLocal<>();
    
    public void setCurrentTenant(String tenant) {
        currentTenant.set(tenant);
    }
    
    public String getCurrentTenant() {
        return currentTenant.get();
    }
    
    public void clear() {
        currentTenant.remove();
    }
}
```

### 4. Adicionar Hibernate Filter

```java
@Entity
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = String.class))
@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class Cliente {
    // ...
}
```

### 5. Interceptor de Tenant

```java
@Component
public class TenantInterceptor extends EmptyInterceptor {
    
    @Autowired
    private TenantContext tenantContext;
    
    @Override
    public boolean onSave(Object entity, Serializable id, Object[] state,
                          String[] propertyNames, Type[] types) {
        if (entity instanceof TenantAware) {
            String tenantId = tenantContext.getCurrentTenant();
            ((TenantAware) entity).setTenantId(tenantId);
        }
        return super.onSave(entity, id, state, propertyNames, types);
    }
}
```

## 🎯 Estratégias de Multi-Tenancy

### 1. Database per Tenant
- Cada tenant tem seu próprio banco de dados
- **Prós**: Isolamento total, fácil backup por tenant
- **Contras**: Mais complexo, maior custo

### 2. Schema per Tenant
- Cada tenant tem seu próprio schema
- **Prós**: Bom isolamento, compartilha recursos
- **Contras**: Requer mudança de schema por request

### 3. Shared Database (Implementado)
- Todos os tenants no mesmo banco, com coluna tenant_id
- **Prós**: Simples, econômico
- **Contras**: Requer cuidado com filtros

## 🔐 Segurança

### Pontos de Atenção

1. **Sempre validar tenant_id**: Nunca confie apenas no ID fornecido pelo cliente
2. **Usar UUID em APIs públicas**: Não exponha IDs sequenciais
3. **Implementar rate limiting por tenant**: Evitar abuso
4. **Logs separados por tenant**: Facilitar auditoria
5. **Backup por tenant**: Permitir restauração individual

### Exemplo de Validação

```java
public void validarAcessoTenant(UUID tenantUuid) {
    String currentTenantUuid = tenantContext.getCurrentTenantUuid();
    if (!tenantUuid.toString().equals(currentTenantUuid)) {
        throw new AcessoNegadoException("Acesso negado ao tenant");
    }
}
```

## 📊 Métricas por Tenant

Considere coletar:
- Número de clientes por tenant
- Uso de recursos por tenant
- Tempo de resposta por tenant
- Erros por tenant

## 🧪 Testando Multi-Tenancy

### Criar Tenants de Teste

```bash
# Tenant 1
curl -X POST http://localhost:8080/api/tenants \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Corretora A",
    "cnpj": "11111111000111",
    "email": "corretoraA@email.com"
  }'

# Tenant 2
curl -X POST http://localhost:8080/api/tenants \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Corretora B",
    "cnpj": "22222222000122",
    "email": "corretoraB@email.com"
  }'
```

### Verificar Isolamento

```bash
# Listar todos os tenants
curl http://localhost:8080/api/tenants

# Buscar por UUID
curl http://localhost:8080/api/tenants/uuid/{uuid}
```

## 📚 Referências

- [Multi-tenancy Patterns](https://docs.microsoft.com/en-us/azure/architecture/patterns/multitenancy)
- [Hibernate Multi-tenancy](https://docs.jboss.org/hibernate/orm/5.6/userguide/html_single/Hibernate_User_Guide.html#multitenacy)
- [Spring Boot Multi-tenancy](https://www.baeldung.com/spring-abstract-routing-data-source)

---

**Status Atual**: ✅ Entidade Tenant implementada  
**Próximo Passo**: Adicionar tenant_id nas entidades relacionadas

