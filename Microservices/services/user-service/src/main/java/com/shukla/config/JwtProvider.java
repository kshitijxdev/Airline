package com.shukla.config;

import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import javax.crypto.SecretKey;
import java.util.Collection;

public class JwtProvider {

    private final SecretKey secretKey = Keys.hmacShaKeyFor(
            JwtConstant.SECRET_KEY.getBytes()
    );

    public String generateToken(Authentication auth, Long userId){
        Collection<? extends GrantedAuthority> authorities =
                auth.getAuthorities();
        String roles = populateAuthorities(authorities);
    }

}
