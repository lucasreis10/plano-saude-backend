package com.lucasreis.planosaude.infraestrutura.tenancy;

public class TenantContext {
    private static final ThreadLocal<Long> tenantId = new ThreadLocal<>();

    public static void set(Long id) {
        tenantId.set(id);
    }

    public static Long get() {
        return tenantId.get();
    }

    public static void clear() {
        tenantId.remove();
    }
}
