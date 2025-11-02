package com.trackx.gateway.utils;


import com.trackx.gateway.filter.AuthenticationFilter;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.flogger.Flogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Arrays;
import java.util.Date;

@Component
public class JwtUtil {
    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);

    @Value("${jwt.secret}")
    private String secretKey;

    public boolean validateToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(key())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return !claims.getExpiration().before(new Date()); // Ensure the token is not expired
        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            System.out.println("Token expired: " + e.getMessage());
        } catch (io.jsonwebtoken.SignatureException e) {
            System.out.println("Invalid JWT signature: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid token: " + e.getMessage());
        }
        return false;
    }

        public boolean isTokenInvalid(String token){
        return isInvalid(token);
    }

    public Claims getClaimsFromToken(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload();
    }

    private boolean isInvalid(String token) {
        return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload().getExpiration().before(new Date());
    }

    private SecretKey key() {
        logger.debug("key ${}",Keys.hmacShaKeyFor(Arrays.toString(secretKey.getBytes()).getBytes()));
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }


    @Autowired(required=false)
    private StringRedisTemplate redisTemplate;

    /**
     * Validate session by sessionId and token stored in Redis
     */
    public boolean isSessionValid(String sessionId, String token) {
        if (redisTemplate == null || sessionId==null || token==null) return true;
        try {
            ValueOperations<String, String> ops = redisTemplate.opsForValue();
            String key = "session:" + sessionId;
            String t = ops.get(key);
            return token.equals(t);
        } catch (Exception ex) {
            System.err.println("Redis check failed: " + ex.getMessage());
            return true;
        }
    }

}
