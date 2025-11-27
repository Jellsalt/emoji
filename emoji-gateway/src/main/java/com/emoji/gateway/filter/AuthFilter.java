package com.emoji.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config> {

    private static final Logger log = LoggerFactory.getLogger(AuthFilter.class);
    private static final String JWT_SECRET = "emoji-secret-key";
    private static final String TOKEN_PREFIX = "Bearer ";

    public AuthFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            
            // 检查是否是公开接口
            String path = request.getPath().value();
            if (isPublicPath(path)) {
                log.info("公开接口访问: {}", path);
                return chain.filter(exchange);
            }
            
            // 检查认证头
            String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            if (authHeader == null || !authHeader.startsWith(TOKEN_PREFIX)) {
                log.warn("未提供认证令牌: {}", path);
                return onError(exchange, "未提供认证令牌", HttpStatus.UNAUTHORIZED);
            }
            
            // 验证 JWT 令牌
            String token = authHeader.substring(TOKEN_PREFIX.length());
            try {
                Claims claims = Jwts.parser()
                    .setSigningKey(JWT_SECRET)
                    .parseClaimsJws(token)
                    .getBody();
                
                String username = claims.getSubject();
                String role = claims.get("role", String.class);
                
                log.info("用户认证成功: username={}, role={}, path={}", username, role, path);
                
                // 添加用户信息到请求头
                ServerHttpRequest modifiedRequest = request.mutate()
                    .header("X-User-Id", claims.getSubject())
                    .header("X-User-Role", role)
                    .build();
                
                return chain.filter(exchange.mutate().request(modifiedRequest).build());
                
            } catch (Exception e) {
                log.error("令牌验证失败: {}", e.getMessage());
                return onError(exchange, "令牌无效", HttpStatus.UNAUTHORIZED);
            }
        };
    }
    
    private boolean isPublicPath(String path) {
        return path.equals("/user/login") || 
               path.equals("/user/register") ||
               path.startsWith("/actuator");
    }
    
    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        return response.setComplete();
    }
    
    public static class Config {
        // 配置属性
    }
}