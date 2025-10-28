package com.lucasreis.planosaude.dominio.repository;

import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository para operações de persistência de TenantEntity
 */
@Repository
public interface TenantRepository extends JpaRepository<TenantEntity, Long> {

    /**
     * Busca tenant por UUID
     */
    Optional<TenantEntity> findByUuid(UUID uuid);

    /**
     * Busca tenants ativos
     */
    List<TenantEntity> findByAtivo(Boolean ativo);

    /**
     * Busca tenants cujo nome contém o termo informado
     */
    @Query("SELECT t FROM TenantEntity t WHERE LOWER(t.nome) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<TenantEntity> buscarPorNome(@Param("termo") String termo);

    /**
     * Verifica se existe tenant com o UUID informado
     */
    boolean existsByUuid(UUID uuid);

    /**
     * Lista todos os tenants ativos
     */
    @Query("SELECT t FROM TenantEntity t WHERE t.ativo = true")
    List<TenantEntity> findAllAtivos();
}

