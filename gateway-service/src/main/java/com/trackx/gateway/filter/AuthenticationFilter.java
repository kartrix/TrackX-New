package com.trackx.gateway.filter;

import com.trackx.gateway.config.RouteValidator;
import com.trackx.gateway.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


@Component
public class AuthenticationFilter implements GlobalFilter, Ordered{

    private static final Logger logger = LoggerFactory.getLogger(AuthenticationFilter.class);

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    RouteValidator routeValidator;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        logger.info("AuthenticationFilter");
       ServerHttpRequest request = exchange.getRequest();
       if(routeValidator.isSecured.test(request)) {

           logger.debug(routeValidator.isSecured.test(request) ? "open" : "secured");
           String token = parseJwt(getJwtFromRequest(exchange));
           if (token == null) {
               return onError(exchange, HttpStatus.I_AM_A_TEAPOT, "Invalid JWT");
           }
           if(!jwtUtil.validateToken(token)){
               return onError(exchange, HttpStatus.I_AM_A_TEAPOT, "Invalid JWT");
           }
           if (jwtUtil.isTokenInvalid(token)) {
               return onError(exchange, HttpStatus.I_AM_A_TEAPOT, "Expired JWT");
           }

           Claims claims = jwtUtil.getClaimsFromToken(token);
                    String sessionId = null;
                    if (exchange.getRequest().getCookies() != null && exchange.getRequest().getCookies().getFirst("sessionId") != null) {
                        sessionId = exchange.getRequest().getCookies().getFirst("sessionId").getValue();
                    } else if (exchange.getRequest().getHeaders().containsKey("sessionId")) {
                        sessionId = exchange.getRequest().getHeaders().getFirst("sessionId");
                    }
                    if (sessionId != null && !jwtUtil.isSessionValid(sessionId, token)) {
                        return onError(exchange, HttpStatus.UNAUTHORIZED, "invalid or expired session");
                    }
           ServerHttpRequest mutatedRequest = request.mutate().header("username", claims.getSubject()).header("roles", String.valueOf(claims.get("roles"))).build();
           logger.info("filtered  exit");

           return chain.filter(exchange.mutate().request(mutatedRequest).build());
       }
        logger.info("secured exit");
        return chain.filter(exchange);
    }

    private String getJwtFromRequest(ServerWebExchange exchange) {
        logger.debug(exchange.getRequest().getHeaders().getFirst("Authorization").toString());
        return exchange.getRequest().getHeaders().getFirst("Authorization");
    }

    private String parseJwt(String jwt) {
        if (jwt != null && jwt.startsWith("Bearer ")) {
            return jwt.substring(7);
        } else {
            return null;
        }
    }

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus status, String message) {
        exchange.getResponse().getHeaders().add("error", message);
        exchange.getResponse().setStatusCode(HttpStatus.valueOf(
                status.value()
        ));
        return exchange.getResponse().setComplete();
    }

    @Override
    public int getOrder() {
        return -2;
    }
}
