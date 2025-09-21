package com.example.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractNameValueGatewayFilterFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class OnceTokenGatewayFilterFactory extends AbstractNameValueGatewayFilterFactory {
    @Override
    public GatewayFilter apply(NameValueConfig config) {
        return new GatewayFilter() {
            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
                //每次响应之前，添加一个一次性令牌
                return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                    String value = config.getValue();
                    if("jwt".equalsIgnoreCase(value)){
                        value = "Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTYxNjQ5NjQwNywiZXhwIjoxNjE2NTAyMDA3fQ.5jx7Y5jx7Y5jx7Y5jx7Y5jx7Y5jx7Y5jx7Y5jx7Y5jx7Y";
                    }
                    if("uuid".equalsIgnoreCase(value)){
                        value = UUID.randomUUID().toString();
                    }
                    exchange.getResponse().getHeaders().add(config.getName(), value );
                }));
            }
        };
    }
}
