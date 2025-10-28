package com.lucasreis.planosaude.dominio.repository;

import com.lucasreis.planosaude.dominio.entity.CorretoraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CorretoraRepository extends JpaRepository<CorretoraEntity, Long> {

    Optional<CorretoraEntity> findByUuid(UUID uuid);

    Optional<CorretoraEntity> findByCnpj(String cnpj);

    boolean existsByCnpj(String cnpj);

    boolean existsByUuid(UUID uuid);

    @Query("SELECT c FROM CorretoraEntity c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<CorretoraEntity> buscarPorNome(@Param("termo") String termo);
}


