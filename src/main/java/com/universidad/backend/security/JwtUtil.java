package com.universidad.backend.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;

import static com.universidad.backend.security.JwtKey.KEY;

public class JwtUtil {

    public static String generarToken(
            String username,
            String rol,
            Integer idAlumno,
            Integer idProfesor
    ) {
        return Jwts.builder()
                .setSubject(username)
                .claim("rol", rol)
                .claim("idAlumno", idAlumno)
                .claim("idProfesor", idProfesor)
                .setIssuedAt(new Date())
                .setExpiration(
                    new Date(System.currentTimeMillis() + 86400000)
                ) // 1 día
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();
    }
}
