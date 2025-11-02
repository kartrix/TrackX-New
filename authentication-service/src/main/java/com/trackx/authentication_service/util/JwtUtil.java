package com.trackx.authentication_service.util;

import com.trackx.authentication_service.entity.Role;

import com.trackx.authentication_service.service.RoleServiceImpl;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.refreshExpirationTime}")
    private long refreshExpirationTime;

    @Value("${jwt.expirationTime}")
    private long expirationTime;

    @Autowired
    RoleServiceImpl roleService;

    public String generateAccessToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", roleService.fetchRoles(username)
                .stream()
                .map(Role::getRoleid).collect(Collectors.joining(",")));
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(key())
                .compact();
    }


    public String getUsernameFromToken(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload().getSubject();
    }

    private boolean isTokenExpired(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload().getExpiration().before(Date.from(Instant.now()));
    }

    public boolean isTokenValid(String token) {
        return !isTokenExpired(token);
    }

    public String generateFirstRefresh(String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles",roleService.fetchRoles(username)
                .stream()
                .map(Role::getName).toList());
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshExpirationTime))
                .signWith(key())
                .compact();
    }
    public String refreshToken(String token) {
        return Jwts.builder().setSubject(getUsernameFromToken(token)).setIssuedAt(new Date(System.currentTimeMillis()))
                .signWith(key()).expiration(new Date(System.currentTimeMillis() + refreshExpirationTime)).compact();
    }

    public Claims getClaimsFromToken(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();
    }

    private SecretKey key() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }


    @Autowired(required=false)
    private StringRedisTemplate redisTemplate;

    /**
     * Store session in Redis: key format session:{sessionId} -> token
     * TTL will be set according to expirationTime (in milliseconds)
     */
    public void storeSession(String sessionId, String token) {
        if (redisTemplate == null || sessionId==null) return;
        try {
            ValueOperations<String, String> ops = redisTemplate.opsForValue();
            String key = "session:" + sessionId;
            ops.set(key, token);
            if (expirationTime > 0) {
                long seconds = expirationTime / 1000;
                redisTemplate.expire(key, java.time.Duration.ofSeconds(seconds));
            }
        } catch (Exception ex) {
            System.err.println("Failed to store session in Redis: " + ex.getMessage());
        }
    }

}
