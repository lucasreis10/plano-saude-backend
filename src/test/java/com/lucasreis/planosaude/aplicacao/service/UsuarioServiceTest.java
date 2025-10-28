package com.lucasreis.planosaude.aplicacao.service;

import com.lucasreis.planosaude.aplicacao.dto.CriarUsuarioRequest;
import com.lucasreis.planosaude.aplicacao.dto.UsuarioDTO;
import com.lucasreis.planosaude.dominio.entity.UsuarioPadrao;
import com.lucasreis.planosaude.dominio.repository.UsuarioRepository;
import com.lucasreis.planosaude.infraestrutura.exception.RegraNegocioException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    @DisplayName("criar - deve criar usuário (setup, execute, verify)")
    void criarUsuario() {
        // setup
        when(usuarioRepository.existsByEmail(anyString())).thenReturn(false);
        UsuarioPadrao salvo = new UsuarioPadrao();
        salvo.setId(1L);
        salvo.setEmail("a@b.com");
        salvo.setNome("User");
        salvo.setAtivo(true);
        when(usuarioRepository.save(any())).thenReturn(salvo);

        // execute
        UsuarioDTO dto = usuarioService.criar(new CriarUsuarioRequest("a@b.com", "senha", "User"));

        // verify
        assertThat(dto.id()).isEqualTo(1L);
        assertThat(dto.email()).isEqualTo("a@b.com");
        verify(usuarioRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("criar - deve falhar ao repetir e-mail (setup, execute, verify)")
    void criarEmailDuplicado() {
        // setup
        when(usuarioRepository.existsByEmail(anyString())).thenReturn(true);

        // execute + verify
        assertThrows(RegraNegocioException.class,
                () -> usuarioService.criar(new CriarUsuarioRequest("a@b.com", "senha", "User")));
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("buscarPorId - deve retornar usuário (setup, execute, verify)")
    void buscarPorId() {
        // setup
        UsuarioPadrao u = new UsuarioPadrao();
        u.setId(10L);
        u.setEmail("x@y.com");
        u.setNome("Nome");
        u.setAtivo(true);
        when(usuarioRepository.findById(anyLong())).thenReturn(Optional.of(u));

        // execute
        UsuarioDTO dto = usuarioService.buscarPorId(10L);

        // verify
        assertThat(dto.id()).isEqualTo(10L);
        assertThat(dto.email()).isEqualTo("x@y.com");
    }
}


