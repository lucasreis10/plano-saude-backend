package com.lucasreis.planosaude.dominio.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("CORRETORA")
@Getter
@Setter
public class UsuarioCorretora extends Usuario {

    @ManyToOne(optional = false)
    @JoinColumn(name = "corretora_id")
    private CorretoraEntity corretora;

    public TenantEntity getTenant() {
        return corretora.getTenant();
    }
}


