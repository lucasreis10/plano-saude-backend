package com.lucasreis.planosaude.infraestrutura.security;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

/**
 * Utilitário simples para decodificar JWT e extrair claims sem validar assinatura.
 * Para produção, substitua por biblioteca JWT com validação (jjwt, nimbus-jose-jwt, etc.).
 */
public class JwtUtils {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public static Map<String, Object> decodePayload(String jwt) {
        try {
            String[] parts = jwt.split("\\.");
            if (parts.length < 2) return Map.of();
            byte[] decoded = Base64.getUrlDecoder().decode(parts[1].getBytes(StandardCharsets.UTF_8));
            return OBJECT_MAPPER.readValue(decoded, Map.class);
        } catch (Exception e) {
            return Map.of();
        }
    }

    public static String extractStringClaim(String jwt, String claimName) {
        Object value = decodePayload(jwt).get(claimName);
        return value != null ? String.valueOf(value) : null;
    }
}


