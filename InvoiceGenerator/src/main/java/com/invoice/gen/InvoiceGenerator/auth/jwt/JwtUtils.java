package com.invoice.gen.InvoiceGenerator.auth.jwt;

import com.invoice.gen.InvoiceGenerator.dto.UserRequest;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtils {

    @Value("${jwt.secretKey}")
    String SECRET_KEY_TOKEN;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY_TOKEN.getBytes(StandardCharsets.UTF_8));
    }

    public String getToken(UserRequest request){

        return Jwts.builder()
                .setSubject(request.getUserEmail())
                .claim("userName",request.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() +1000*60*10))
                .signWith(getSecretKey())
                .compact();
    }
}
