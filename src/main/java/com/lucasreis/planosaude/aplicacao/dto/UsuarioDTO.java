package com.lucasreis.planosaude.aplicacao.dto;

import com.lucasreis.planosaude.dominio.entity.TipoUsuario;
import com.lucasreis.planosaude.dominio.entity.Usuario;

public record UsuarioDTO(
        Long id,
        String email,
        String nome,
        Boolean ativo,
        TipoUsuario tipo
) {
    public static UsuarioDTO fromEntity(Usuario u) {
        return new UsuarioDTO(u.getId(), u.getEmail(), u.getNome(), u.getAtivo(), u.getTipo());
    }
}


