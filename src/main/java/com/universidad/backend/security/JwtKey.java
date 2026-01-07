package com.universidad.backend.security;

import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;

public class JwtKey {

    public static final String SECRET =
            "clave-super-secreta-universidad-2025";

    public static final Key KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
}
