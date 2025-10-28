package com.lucasreis.planosaude.aplicacao.dto;

import com.lucasreis.planosaude.dominio.entity.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CriarUsuarioRequest(
        @Email @NotBlank String email,
        @NotBlank String senha,
        @NotBlank String nome,
        TipoUsuario tipo,
        Long corretoraId
) {}


