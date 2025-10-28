package com.lucasreis.planosaude.aplicacao.service;

import com.lucasreis.planosaude.aplicacao.dto.CriarTenantRequest;
import com.lucasreis.planosaude.aplicacao.dto.TenantDTO;
import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import com.lucasreis.planosaude.dominio.repository.TenantRepository;
import com.lucasreis.planosaude.infraestrutura.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Serviço responsável pela lógica de negócio relacionada a Tenants
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TenantService {

    private final TenantRepository tenantRepository;

    /**
     * Cria um novo tenant
     */
    public TenantDTO criarTenant(CriarTenantRequest request) {
        log.info("Criando novo tenant: {}", request.getNome());

        TenantEntity tenant = request.toEntity();
        TenantEntity tenantSalvo = tenantRepository.save(tenant);

        log.info("Tenant criado com sucesso. ID: {}, UUID: {}", tenantSalvo.getId(), tenantSalvo.getUuid());
        return TenantDTO.fromEntity(tenantSalvo);
    }

    /**
     * Busca tenant por ID
     */
    @Transactional(readOnly = true)
    public TenantDTO buscarPorId(Long id) {
        log.debug("Buscando tenant com ID: {}", id);
        TenantEntity tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tenant não encontrado com ID: " + id));
        return TenantDTO.fromEntity(tenant);
    }

    /**
     * Busca tenant por UUID
     */
    @Transactional(readOnly = true)
    public TenantDTO buscarPorUuid(UUID uuid) {
        log.debug("Buscando tenant com UUID: {}", uuid);
        TenantEntity tenant = tenantRepository.findByUuid(uuid)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tenant não encontrado com UUID: " + uuid));
        return TenantDTO.fromEntity(tenant);
    }

    /**
     * Lista todos os tenants
     */
    @Transactional(readOnly = true)
    public List<TenantDTO> listarTodos() {
        log.debug("Listando todos os tenants");
        return tenantRepository.findAll().stream()
                .map(TenantDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Lista apenas tenants ativos
     */
    @Transactional(readOnly = true)
    public List<TenantDTO> listarAtivos() {
        log.debug("Listando tenants ativos");
        return tenantRepository.findAllAtivos().stream()
                .map(TenantDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca tenants por nome
     */
    @Transactional(readOnly = true)
    public List<TenantDTO> buscarPorNome(String nome) {
        log.debug("Buscando tenants com nome contendo: {}", nome);
        return tenantRepository.buscarPorNome(nome).stream()
                .map(TenantDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Atualiza o nome de um tenant
     */
    public TenantDTO atualizarNome(Long id, String novoNome) {
        log.info("Atualizando nome do tenant ID {}", id);
        TenantEntity tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tenant não encontrado com ID: " + id));

        tenant.setNome(novoNome);
        TenantEntity tenantAtualizado = tenantRepository.save(tenant);

        log.info("Nome do tenant atualizado com sucesso");
        return TenantDTO.fromEntity(tenantAtualizado);
    }

    /**
     * Ativa ou desativa um tenant
     */
    public TenantDTO alterarStatus(Long id, Boolean ativo) {
        log.info("Alterando status do tenant ID {} para {}", id, ativo);
        TenantEntity tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tenant não encontrado com ID: " + id));

        tenant.setAtivo(ativo);
        TenantEntity tenantAtualizado = tenantRepository.save(tenant);

        log.info("Status do tenant alterado com sucesso");
        return TenantDTO.fromEntity(tenantAtualizado);
    }

    /**
     * Ativa ou desativa um tenant por UUID
     */
    public TenantDTO alterarStatusPorUuid(UUID uuid, Boolean ativo) {
        log.info("Alterando status do tenant UUID {} para {}", uuid, ativo);
        TenantEntity tenant = tenantRepository.findByUuid(uuid)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tenant não encontrado com UUID: " + uuid));

        tenant.setAtivo(ativo);
        TenantEntity tenantAtualizado = tenantRepository.save(tenant);

        log.info("Status do tenant alterado com sucesso");
        return TenantDTO.fromEntity(tenantAtualizado);
    }

    /**
     * Atualiza dados de um tenant
     */
    public TenantDTO atualizarTenant(Long id, TenantDTO tenantDTO) {
        log.info("Atualizando tenant ID: {}", id);
        TenantEntity tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tenant não encontrado com ID: " + id));

        // Atualiza apenas os campos permitidos (não altera UUID)
        if (tenantDTO.nome() != null) {
            tenant.setNome(tenantDTO.nome());
        }
        if (tenantDTO.ativo() != null) {
            tenant.setAtivo(tenantDTO.ativo());
        }

        TenantEntity tenantAtualizado = tenantRepository.save(tenant);
        log.info("Tenant atualizado com sucesso");
        return TenantDTO.fromEntity(tenantAtualizado);
    }

    /**
     * Deleta um tenant permanentemente
     */
    public void deletarTenant(Long id) {
        log.warn("Deletando tenant ID: {}", id);
        if (!tenantRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Tenant não encontrado com ID: " + id);
        }
        tenantRepository.deleteById(id);
        log.warn("Tenant deletado com sucesso");
    }
}

