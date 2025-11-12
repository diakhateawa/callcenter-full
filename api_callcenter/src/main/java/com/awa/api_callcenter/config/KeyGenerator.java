package com.awa.api_callcenter.config;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

/**
 * Utilitaire pour générer une clé JWT à partir d'une chaîne secrète.
 */
public class KeyGenerator {

    private KeyGenerator() {
        // Classe utilitaire : constructeur privé
    }

    public static SecretKey generateKey(String secret) {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
}

