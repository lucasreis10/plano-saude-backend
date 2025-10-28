package com.lucasreis.planosaude.aplicacao.service;

import com.lucasreis.planosaude.aplicacao.dto.CriarCorretoraRequest;
import com.lucasreis.planosaude.aplicacao.dto.CorretoraDTO;
import com.lucasreis.planosaude.dominio.entity.CorretoraEntity;
import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import com.lucasreis.planosaude.dominio.repository.CorretoraRepository;
import com.lucasreis.planosaude.dominio.repository.TenantRepository;
import com.lucasreis.planosaude.infraestrutura.exception.RecursoNaoEncontradoException;
import com.lucasreis.planosaude.infraestrutura.tenancy.TenantContext;
import com.lucasreis.planosaude.infraestrutura.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CorretoraService {

    private final CorretoraRepository corretoraRepository;
    private final TenantRepository tenantRepository;

    public CorretoraDTO criar(CriarCorretoraRequest request) {
        log.info("Criando corretora CNPJ {}", request.cnpj());

        if (corretoraRepository.existsByCnpj(request.cnpj())) {
            throw new RegraNegocioException("Já existe corretora com este CNPJ");
        }

        CorretoraEntity entity = request.toEntity();
        CorretoraEntity salvo = corretoraRepository.save(entity);
        return CorretoraDTO.fromEntity(salvo);
    }

    @Transactional(readOnly = true)
    public CorretoraDTO buscarPorId(Long id) {
        CorretoraEntity e = corretoraRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Corretora não encontrada: " + id));
        return CorretoraDTO.fromEntity(e);
    }

    @Transactional(readOnly = true)
    public CorretoraDTO buscarPorUuid(UUID uuid) {
        CorretoraEntity e = corretoraRepository.findByUuid(uuid)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Corretora não encontrada: " + uuid));
        return CorretoraDTO.fromEntity(e);
    }

    @Transactional(readOnly = true)
    public CorretoraDTO buscarPorCnpj(String cnpj) {
        CorretoraEntity e = corretoraRepository.findByCnpj(cnpj)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Corretora não encontrada: " + cnpj));
        return CorretoraDTO.fromEntity(e);
    }

    @Transactional(readOnly = true)
    public List<CorretoraDTO> listarPorNome(String termo) {
        return corretoraRepository.buscarPorNome(termo).stream()
                .map(CorretoraDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CorretoraDTO atualizar(Long id, CorretoraDTO dto) {
        CorretoraEntity e = corretoraRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Corretora não encontrada: " + id));

        if (dto.nome() != null) e.setNome(dto.nome());

        return CorretoraDTO.fromEntity(corretoraRepository.save(e));
    }

    public void deletar(Long id) {
        if (!corretoraRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Corretora não encontrada: " + id);
        }
        corretoraRepository.deleteById(id);
    }
}


