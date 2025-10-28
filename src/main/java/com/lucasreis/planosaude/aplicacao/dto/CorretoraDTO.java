package com.lucasreis.planosaude.aplicacao.dto;

import com.lucasreis.planosaude.dominio.entity.CorretoraEntity;

import java.time.LocalDateTime;
import java.util.UUID;

public record CorretoraDTO(
        Long id,
        UUID uuid,
        String nome,
        String cnpj,
        Long tenantId,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao
) {
    public static CorretoraDTO fromEntity(CorretoraEntity e) {
        return new CorretoraDTO(
                e.getId(),
                e.getUuid(),
                e.getNome(),
                e.getCnpj(),
                e.getTenant() != null ? e.getTenant().getId() : null,
                e.getDataCriacao(),
                e.getDataAtualizacao()
        );
    }

    public CorretoraEntity toEntity() {
        CorretoraEntity e = new CorretoraEntity();
        e.setId(this.id);
        e.setUuid(this.uuid);
        e.setNome(this.nome);
        e.setCnpj(this.cnpj);
        return e;
    }
}


