package com.vois.orderprocess.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@Component
public class JwtRoleConverter implements
        Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {

        List<GrantedAuthority> authorities =
                new ArrayList<>();

        Map<String, Object> realmAccess =
                jwt.getClaimAsMap("realm_access");

        if (realmAccess == null) {
            return authorities;
        }

        Object roles = realmAccess.get("roles");

        if (roles instanceof Collection<?> roleList) {

            for (Object role : roleList) {

                authorities.add(
                        new SimpleGrantedAuthority(
                                "ROLE_" + role.toString()
                        )
                );
            }
        }

        return authorities;
    }
}
