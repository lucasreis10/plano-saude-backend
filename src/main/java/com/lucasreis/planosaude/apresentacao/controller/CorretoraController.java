package com.lucasreis.planosaude.apresentacao.controller;

import com.lucasreis.planosaude.aplicacao.dto.CriarCorretoraRequest;
import com.lucasreis.planosaude.aplicacao.dto.CorretoraDTO;
import com.lucasreis.planosaude.aplicacao.service.CorretoraService;
import com.lucasreis.planosaude.apresentacao.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/corretoras")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Corretoras", description = "Endpoints para gerenciamento de corretoras")
public class CorretoraController {

    private final CorretoraService corretoraService;

    @PostMapping
    @Operation(summary = "Criar corretora", description = "Cria uma nova corretora vinculada a um tenant")
    public ResponseEntity<ApiResponse<CorretoraDTO>> criar(
            @Valid @RequestBody CriarCorretoraRequest request) {
        log.info("Request para criar corretora: {} - CNPJ {}", request.nome(), request.cnpj());
        CorretoraDTO criada = corretoraService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.sucesso("Corretora criada com sucesso", criada));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", description = "Retorna uma corretora pelo ID")
    public ResponseEntity<ApiResponse<CorretoraDTO>> buscarPorId(
            @Parameter(description = "ID da corretora") @PathVariable Long id) {
        CorretoraDTO dto = corretoraService.buscarPorId(id);
        return ResponseEntity.ok(ApiResponse.sucesso(dto));
    }

    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Buscar por UUID", description = "Retorna uma corretora pelo UUID")
    public ResponseEntity<ApiResponse<CorretoraDTO>> buscarPorUuid(
            @Parameter(description = "UUID da corretora") @PathVariable UUID uuid) {
        CorretoraDTO dto = corretoraService.buscarPorUuid(uuid);
        return ResponseEntity.ok(ApiResponse.sucesso(dto));
    }

    @GetMapping("/cnpj/{cnpj}")
    @Operation(summary = "Buscar por CNPJ", description = "Retorna uma corretora pelo CNPJ (apenas números)")
    public ResponseEntity<ApiResponse<CorretoraDTO>> buscarPorCnpj(
            @Parameter(description = "CNPJ (14 dígitos)") @PathVariable String cnpj) {
        CorretoraDTO dto = corretoraService.buscarPorCnpj(cnpj);
        return ResponseEntity.ok(ApiResponse.sucesso(dto));
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar por nome", description = "Busca corretoras cujo nome contém o termo informado")
    public ResponseEntity<ApiResponse<List<CorretoraDTO>>> buscarPorNome(
            @Parameter(description = "Termo de busca") @RequestParam String nome) {
        List<CorretoraDTO> lista = corretoraService.listarPorNome(nome);
        return ResponseEntity.ok(ApiResponse.sucesso(lista));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar corretora", description = "Atualiza os dados de uma corretora existente")
    public ResponseEntity<ApiResponse<CorretoraDTO>> atualizar(
            @Parameter(description = "ID da corretora") @PathVariable Long id,
            @RequestBody CorretoraDTO dto) {
        CorretoraDTO atualizado = corretoraService.atualizar(id, dto);
        return ResponseEntity.ok(ApiResponse.sucesso("Corretora atualizada com sucesso", atualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar corretora", description = "Remove uma corretora do sistema")
    public ResponseEntity<ApiResponse<Void>> deletar(
            @Parameter(description = "ID da corretora") @PathVariable Long id) {
        corretoraService.deletar(id);
        return ResponseEntity.ok(ApiResponse.sucesso("Corretora deletada com sucesso", null));
    }
}


