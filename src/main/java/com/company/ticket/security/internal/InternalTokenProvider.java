package com.company.ticket.security.internal;

import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Component;
import com.company.ticket.config.JwtProperties;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class InternalTokenProvider {

    private final Key signingKey;

    public InternalTokenProvider(JwtProperties properties) {
        this.signingKey = Keys.hmacShaKeyFor(properties.getSecret().getBytes());
    }

    public String generateToken() {

        Date now = new Date();
        Date expiry = new Date(now.getTime() + 300000);

        return Jwts.builder().setIssuer("auth-service").claim("type", "internal").claim("service", "ticket-service")
                .setIssuedAt(now).setExpiration(expiry).signWith(signingKey).compact();
    }
}
