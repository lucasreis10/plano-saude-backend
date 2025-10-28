package com.lucasreis.planosaude.aplicacao.dto;

import com.lucasreis.planosaude.dominio.entity.CorretoraEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CriarCorretoraRequest(
        @NotBlank(message = "Nome é obrigatório") String nome,
        @NotBlank(message = "CNPJ é obrigatório") @Pattern(regexp = "\\d{14}", message = "CNPJ deve conter 14 dígitos") String cnpj,
        Long tenantId
) {
    public CorretoraEntity toEntity() {
        CorretoraEntity e = new CorretoraEntity();
        e.setNome(nome);
        e.setCnpj(cnpj);
        // Tenant será aplicado pelo TenantEntityListener
        return e;
    }
}


