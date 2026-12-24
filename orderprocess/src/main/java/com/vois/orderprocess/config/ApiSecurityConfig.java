
package com.vois.orderprocess.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class ApiSecurityConfig {

    // Convert Keycloak roles into Spring Security roles
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter(
            JwtRoleConverter roleConverter) {

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(
                roleConverter);

        return converter;
    }

    // 1. OAuth2 Security for Business REST APIs
    @Bean
    @Order(1)
    public SecurityFilterChain apiSecurity(
            HttpSecurity http,
            JwtAuthenticationConverter converter)
            throws Exception {

        http
                .securityMatcher(
                        new AntPathRequestMatcher("/api/**"))

                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // Security test endpoints
                        .requestMatchers(
                                new AntPathRequestMatcher(
                                        "/api/security/**"))
                        .authenticated()

                        // Start Order Process
                        .requestMatchers(
                                new AntPathRequestMatcher(
                                        "/api/order/start",
                                        HttpMethod.POST.name()))
                        .hasRole("ORDER_EXECUTIVE")

                        // View Orders
                        .requestMatchers(
                                new AntPathRequestMatcher(
                                        "/api/order/**",
                                        HttpMethod.GET.name()))
                        .hasAnyRole(
                                "ORDER_EXECUTIVE",
                                "ORDER_MANAGER",
                                "SUPPORT_ENGINEER",
                                "AUDITOR")

                        // Payment Operations
                        .requestMatchers(
                                new AntPathRequestMatcher(
                                        "/api/payments/**"))
                        .hasRole("PAYMENT_OFFICER")

                        // Deny all other API requests
                        .anyRequest().denyAll()
                )

                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt ->
                                jwt.jwtAuthenticationConverter(
                                        converter)));

        return http.build();
    }

    // 2. Camunda Web Application Security
    @Bean
    @Order(2)
    public SecurityFilterChain camundaSecurity(
            HttpSecurity http) throws Exception {

        http
                .securityMatcher(
                        new OrRequestMatcher(
                                new AntPathRequestMatcher(
                                        "/camunda"),

                                new AntPathRequestMatcher(
                                        "/camunda/**"),

                                new AntPathRequestMatcher(
                                        "/forms/**")
                        )
                )

                .authorizeHttpRequests(auth ->
                        auth.anyRequest().permitAll())

                .csrf(csrf -> csrf.disable())

                .requestCache(cache -> cache.disable());

        return http.build();
    }

    // 3. Swagger and OpenAPI Security
    @Bean
    @Order(3)
    public SecurityFilterChain swaggerSecurity(
            HttpSecurity http) throws Exception {

        http
                .securityMatcher(
                        new OrRequestMatcher(
                                new AntPathRequestMatcher(
                                        "/swagger-ui.html"),

                                new AntPathRequestMatcher(
                                        "/swagger-ui/**"),

                                new AntPathRequestMatcher(
                                        "/v3/api-docs"),

                                new AntPathRequestMatcher(
                                        "/v3/api-docs/**")
                        )
                )

                .authorizeHttpRequests(auth ->
                        auth.anyRequest().permitAll());

        return http.build();
    }

    // 4. Default Security - Deny Unknown Endpoints
    @Bean
    @Order(4)
    public SecurityFilterChain defaultSecurity(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .dispatcherTypeMatchers(
                                DispatcherType.ERROR)
                        .permitAll()

                        .anyRequest().denyAll()
                )

                .requestCache(cache -> cache.disable());

        return http.build();
    }
}
