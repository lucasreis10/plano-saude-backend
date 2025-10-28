package com.lucasreis.planosaude.aplicacao.dto;

import com.lucasreis.planosaude.dominio.entity.TenantEntity;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO para transferência de dados de Tenant
 */
public record TenantDTO(
        Long id,
        UUID uuid,
        String nome,
        Boolean ativo,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
    /**
     * Converte uma entidade TenantEntity para DTO
     */
    public static TenantDTO fromEntity(TenantEntity tenant) {
        return new TenantDTO(
                tenant.getId(),
                tenant.getUuid(),
                tenant.getNome(),
                tenant.getAtivo(),
                tenant.getDataCriacao(),
                tenant.getDataAtualizacao()
        );
    }

    /**
     * Converte o DTO para entidade TenantEntity
     */
    public TenantEntity toEntity() {
        TenantEntity tenant = new TenantEntity();
        tenant.setId(this.id);
        tenant.setUuid(this.uuid);
        tenant.setNome(this.nome);
        tenant.setAtivo(this.ativo);
        return tenant;
    }
}

