package com.springProject.rateLimiter.util;

import com.springProject.rateLimiter.model.CustomUserdetails;
import com.springProject.rateLimiter.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {

    private final long expire=1000*10;
    private Key getSigningKey() {
        String secretKey = "fbdyfuqendifbbDUQNWNFIDENUFN23WTE734E8WR323MK";
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
    public String build(CustomUserdetails customUserDetails){

        return Jwts.builder()
                .setSubject(customUserDetails.getUsername()) // username
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*10))
                .signWith(getSigningKey())
                .compact();

    }


    public String extractUsername(String jwt){
        return extractClaim(jwt, Claims::getSubject);
    }

    public boolean validateToken(String token, UserDetails userDetails){
        final String username=extractUsername(token);

        return (
                username.equals(userDetails.getUsername())&& !isExpired(token)
                );
    }


    private boolean isExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token){
        return extractClaim(token,Claims::getExpiration);
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody();
    }

}
