package com.atlas.bank.shared.config;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Accounts
                        .requestMatchers(HttpMethod.POST, "/api/v1/accounts").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/accounts").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/accounts/{id}")
                        .hasAnyRole("USER", "ADMIN")
                        // Transactions
                        .requestMatchers(HttpMethod.POST, "/api/v1/transactions/transfer")
                        .hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/transactions/{id}/transactions")
                        .hasAnyRole("USER", "ADMIN")
                        // H2
                        .requestMatchers("/h2-console/**").permitAll()
                        .anyRequest().authenticated()

                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(
                                        jwtAuthenticationConverter())))
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .csrf(csrf -> csrf.disable());

        return http.build();
    }

    private JwtAuthenticationConverter jwtAuthenticationConverter() {
        var converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(
                jwt -> {
                    var realmsAccess = jwt.getClaimAsMap("realm_access");
                    if (realmsAccess == null ||
                            realmsAccess.get("roles") == null) {
                        return List.of();
                    }
                    var roles = ((List<?>) realmsAccess.get("roles"))
                            .stream()
                            .filter(String.class::isInstance)
                            .map(String.class::cast)
                            .toList();
                
                    return roles.stream()
                    .map(role -> new SimpleGrantedAuthority(role) )
                            .collect(Collectors.toList()); 
                });

        return converter; 
    }

}
