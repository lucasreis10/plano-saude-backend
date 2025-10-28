package com.lucasreis.planosaude.infraestrutura.config;

import com.lucasreis.planosaude.infraestrutura.tenancy.TenantRequestFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class SecurityFiltersConfig {

    private final TenantRequestFilter tenantRequestFilter;

    @Bean
    public FilterRegistrationBean<TenantRequestFilter> tenantFilterRegistration() {
        FilterRegistrationBean<TenantRequestFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(tenantRequestFilter);
        registration.setOrder(1);
        registration.addUrlPatterns("/*");
        return registration;
    }
}


