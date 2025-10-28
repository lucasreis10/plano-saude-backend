package com.lucasreis.planosaude.infraestrutura.tenancy;

import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import com.lucasreis.planosaude.dominio.repository.TenantRepository;
import com.lucasreis.planosaude.infraestrutura.security.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class TenantRequestFilter extends OncePerRequestFilter {

    private final TenantRepository tenantRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        try {
            String auth = request.getHeader("Authorization");
            if (auth != null && auth.startsWith("Bearer ")) {
                String token = auth.substring(7);
                String tenantUuidStr = JwtUtils.extractStringClaim(token, "tenant_uuid");
                if (tenantUuidStr == null) {
                    tenantUuidStr = JwtUtils.extractStringClaim(token, "tenantId");
                }

                if (tenantUuidStr != null) {
                    try {
                        UUID tenantUuid = UUID.fromString(tenantUuidStr);
                        Optional<TenantEntity> optTenant = tenantRepository.findByUuid(tenantUuid);
                        optTenant.ifPresent(tenant -> TenantContext.set(tenant.getId()));
                    } catch (IllegalArgumentException e) {
                        log.warn("Claim tenant_uuid inválida: {}", tenantUuidStr);
                    }
                }
            }

            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}


