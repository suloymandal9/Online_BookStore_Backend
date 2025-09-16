package com.example.Online.Bookstore.Backend.API.Util;

import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtUtil {
    private final String secret = "mysupersecretkey";
    private final long expiration = 86400000; // 1 day

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(SignatureAlgorithm.HS512, secret)
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}


/*
JWT Utility Class Summary (Interview Perspective)

Purpose:
This class is a utility component in Spring Boot that handles JWT (JSON Web Token) generation and validation. It ensures secure user authentication without storing session state on the server.

Key Elements:

Secret Key – Used to sign and verify the JWT, ensuring integrity.

Expiration Time – Token validity is set to 24 hours (1 day).

Main Methods:

generateToken(String username)

Creates a JWT with the given username as the subject, sets an expiry, and signs it using the HS512 algorithm with the secret key.

Returns the compact JWT string.

extractUsername(String token)

Parses and validates the token using the secret key.

Extracts and returns the username (subject) from the token’s claims.

Use Case:

On login, the server generates a JWT and sends it to the client.

For subsequent requests, the client sends the JWT in headers.

The server validates it and extracts the username for authorization, without maintaining session state.
 */
