package com.lucasreis.planosaude.apresentacao.controller;

import com.lucasreis.planosaude.aplicacao.dto.CriarUsuarioRequest;
import com.lucasreis.planosaude.aplicacao.dto.UsuarioDTO;
import com.lucasreis.planosaude.aplicacao.service.UsuarioService;
import com.lucasreis.planosaude.apresentacao.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Usuarios", description = "Endpoints para gerenciamento de usuários")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "Criar usuário")
    public ResponseEntity<ApiResponse<UsuarioDTO>> criar(@Valid @RequestBody CriarUsuarioRequest request) {
        log.info("Criando usuário: {}", request.email());
        UsuarioDTO dto = usuarioService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.sucesso("Usuário criado", dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID")
    public ResponseEntity<ApiResponse<UsuarioDTO>> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.sucesso(usuarioService.buscarPorId(id)));
    }

    @GetMapping
    @Operation(summary = "Listar usuários")
    public ResponseEntity<ApiResponse<List<UsuarioDTO>>> listar() {
        return ResponseEntity.ok(ApiResponse.sucesso(usuarioService.listar()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar usuário")
    public ResponseEntity<ApiResponse<UsuarioDTO>> atualizar(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        UsuarioDTO atualizado = usuarioService.atualizar(id, dto);
        return ResponseEntity.ok(ApiResponse.sucesso("Usuário atualizado", atualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar usuário")
    public ResponseEntity<ApiResponse<Void>> deletar(@PathVariable Long id) {
        usuarioService.deletar(id);
        return ResponseEntity.ok(ApiResponse.sucesso("Usuário deletado", null));
    }
}


