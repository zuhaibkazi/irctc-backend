package com.project.irctc.DTO;

import org.springframework.security.core.userdetails.UserDetails;

public record JWTResponse(
        String token,
        UserDetails userDetails
) {
}
