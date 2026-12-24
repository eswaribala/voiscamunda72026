
package com.vois.orderprocess.adapter.in.rest;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/security")
public class SecurityTestController {

    // Test OAuth2 Authentication
    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(
            @AuthenticationPrincipal Jwt jwt,
            Authentication authentication) {

        String username =
                jwt.getClaimAsString("preferred_username");

        return Map.of(
                "subject", jwt.getSubject(),

                "username",
                username == null
                        ? jwt.getSubject()
                        : username,

                "roles", authentication.getAuthorities(),

                "issuer", jwt.getIssuer().toString(),

                "audience", jwt.getAudience(),

                "message",
                "OAuth2 Authentication Successful"
        );
    }

    // Test Order Executive Authorization
    @GetMapping("/order")
    @PreAuthorize("hasRole('ORDER_EXECUTIVE')")
    public Map<String, String> orderAccess() {

        return Map.of(
                "message", "Order access granted",
                "requiredRole", "ORDER_EXECUTIVE"
        );
    }

    // Test Payment Officer Authorization
    @GetMapping("/payment")
    @PreAuthorize("hasRole('PAYMENT_OFFICER')")
    public Map<String, String> paymentAccess() {

        return Map.of(
                "message", "Payment access granted",
                "requiredRole", "PAYMENT_OFFICER"
        );
    }
}
