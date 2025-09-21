package com.example.gateway.predicate;

import jakarta.validation.constraints.NotEmpty;
import org.springframework.cloud.gateway.handler.predicate.AbstractRoutePredicateFactory;
import org.springframework.cloud.gateway.handler.predicate.GatewayPredicate;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ServerWebExchange;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

@Component
public class VipRoutePredicateFactory extends AbstractRoutePredicateFactory<VipRoutePredicateFactory.Config> {

    public VipRoutePredicateFactory() {
        super(Config.class);
    }

    public List<String> shortcutFieldOrder() {
        return Arrays.asList("param", "value");
    }

    public Predicate<ServerWebExchange> apply(Config config) {
        return new GatewayPredicate() {
            public boolean test(ServerWebExchange exchange) {
                ServerHttpRequest request = exchange.getRequest();
                String param = request.getQueryParams().getFirst(config.getParam());
                return StringUtils.hasText(param) && param.equals(config.getValue());
            }
        };
    }

            //可配置参数
            @Validated
            public static class Config {
                private @NotEmpty String param;
                private @NotEmpty String value;

                public Config() {
                }

                public void setParam(@NotEmpty String param) {
                    this.param = param;
                }

                public @NotEmpty String getValue() {
                    return value;
                }

                public void setValue(@NotEmpty String value) {
                    this.value = value;
                }

                public String getParam() {
                    return this.param;
                }
            }
    }
