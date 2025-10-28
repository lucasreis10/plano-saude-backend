package com.lucasreis.planosaude.aplicacao.dto;

import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para criação de um novo Tenant
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CriarTenantRequest {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    /**
     * Converte o request para entidade TenantEntity
     */
    public TenantEntity toEntity() {
        TenantEntity tenant = new TenantEntity();
        tenant.setNome(this.nome);
        tenant.setAtivo(true); // Tenant inicia como ativo
        return tenant;
    }
}

