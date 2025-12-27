// 예제 19.12 구성 클래스

package com.freebz.ssia.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class ProjectConfig {

    @Value("${jwk.endpoint}")
    private String jwkEndpoint;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(
        ServerHttpSecurity http) {

        return http.authorizeExchange()
                        .anyExchange().authenticated()
                    .and().oauth2ResourceServer()
                        .jwt(jwtSpec -> {
                            jwtSpec.jwkSetUri(jwkEndpoint);
                        })
                    .and().build();
    }
}