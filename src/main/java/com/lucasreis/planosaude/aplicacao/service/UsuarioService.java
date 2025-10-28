package com.lucasreis.planosaude.aplicacao.service;

import com.lucasreis.planosaude.aplicacao.dto.CriarUsuarioRequest;
import com.lucasreis.planosaude.aplicacao.dto.UsuarioDTO;
import com.lucasreis.planosaude.dominio.entity.*;
import com.lucasreis.planosaude.dominio.repository.UsuarioRepository;
import com.lucasreis.planosaude.dominio.repository.CorretoraRepository;
import com.lucasreis.planosaude.infraestrutura.exception.RecursoNaoEncontradoException;
import com.lucasreis.planosaude.infraestrutura.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final CorretoraRepository corretoraRepository;

    public UsuarioDTO criar(CriarUsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new RegraNegocioException("Já existe usuário com este e-mail");
        }
        String senhaHash = passwordEncoder.encode(request.senha());
        Usuario usuario;
        if (request.tipo() == TipoUsuario.ADMIN) {
            Admin a = new Admin();
            a.setEmail(request.email());
            a.setSenhaHash(senhaHash);
            a.setNome(request.nome());
            a.setAtivo(true);
            usuario = a;
        } else if (request.tipo() == TipoUsuario.CORRETORA) {
            UsuarioCorretora uc = new UsuarioCorretora();
            uc.setEmail(request.email());
            uc.setSenhaHash(senhaHash);
            uc.setNome(request.nome());
            uc.setAtivo(true);
            CorretoraEntity c = corretoraRepository.findById(request.corretoraId())
                    .orElseThrow(() -> new RegraNegocioException("Corretora não encontrada: " + request.corretoraId()));
            uc.setCorretora(c);
            usuario = uc;
        } else if (request.tipo() == TipoUsuario.CORRETOR) {
            Corretor cr = new Corretor();
            cr.setEmail(request.email());
            cr.setSenhaHash(senhaHash);
            cr.setNome(request.nome());
            cr.setAtivo(true);
            CorretoraEntity c = corretoraRepository.findById(request.corretoraId())
                    .orElseThrow(() -> new RegraNegocioException("Corretora não encontrada: " + request.corretoraId()));
            cr.setCorretora(c);
            usuario = cr;
        } else {
            throw new RegraNegocioException("Tipo de usuário inválido");
        }
        usuario = usuarioRepository.save(usuario);
        return UsuarioDTO.fromEntity(usuario);
    }

    @Transactional(readOnly = true)
    public UsuarioDTO buscarPorId(Long id) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado: " + id));
        return UsuarioDTO.fromEntity(u);
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> listar() {
        return usuarioRepository.findAll().stream().map(UsuarioDTO::fromEntity).collect(Collectors.toList());
    }

    public UsuarioDTO atualizar(Long id, UsuarioDTO dto) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado: " + id));
        if (dto.nome() != null) u.setNome(dto.nome());
        if (dto.ativo() != null) u.setAtivo(dto.ativo());
        return UsuarioDTO.fromEntity(usuarioRepository.save(u));
    }

    public void deletar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Usuário não encontrado: " + id);
        }
        usuarioRepository.deleteById(id);
    }
}


