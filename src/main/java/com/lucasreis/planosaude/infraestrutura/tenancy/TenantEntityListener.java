package com.lucasreis.planosaude.infraestrutura.tenancy;

import com.lucasreis.planosaude.dominio.entity.BaseEntity;
import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import com.lucasreis.planosaude.dominio.repository.TenantRepository;
import com.lucasreis.planosaude.infraestrutura.config.SpringContext;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class TenantEntityListener {

    @PrePersist
    @PreUpdate
    public void aplicarTenant(Object entidade) {
        if (entidade instanceof BaseEntity baseEntity) {
            Long currentTenantId = TenantContext.get();
            if (currentTenantId == null) {
                throw new IllegalStateException("Tenant não definido no contexto");
            }

            TenantEntity entidadeTenant = baseEntity.getTenant();
            if (entidadeTenant == null) {
                TenantRepository repo = SpringContext.getBean(TenantRepository.class);
                TenantEntity tenant = repo.findById(currentTenantId)
                        .orElseThrow(() -> new IllegalStateException("Tenant do contexto não encontrado"));
                baseEntity.setTenant(tenant);
            } else if (!currentTenantId.equals(entidadeTenant.getId())) {
                throw new SecurityException("Tentativa de gravar com tenant incorreto");
            }
        }
    }
}


