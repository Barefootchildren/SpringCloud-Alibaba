package com.coder.config;

import jakarta.annotation.Resource;
import lombok.Data;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;


@Component
public class TokenGatewayFilterFactory extends AbstractGatewayFilterFactory<TokenGatewayFilterFactory.Config> {
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public TokenGatewayFilterFactory() {
        super(Config.class);
    }
    @Override
    public List<String> shortcutFieldOrder() {
        return super.shortcutFieldOrder();
    }
    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            Map<String, String> variables = ServerWebExchangeUtils.getUriTemplateVariables(exchange);
            String v = variables.get("v");
            List<String> token = exchange.getRequest().getHeaders().get(v);
            if(token!=null){
                String s = token.get(0);
                if(!s.equals(stringRedisTemplate.opsForValue().get(v))){
                    throw new RuntimeException("token不合法");
                }
            }else {
                throw new RuntimeException("token不存在");
            }
            return chain.filter(exchange);
        };
        }
    @Data
    public static class Config {
    }
}
