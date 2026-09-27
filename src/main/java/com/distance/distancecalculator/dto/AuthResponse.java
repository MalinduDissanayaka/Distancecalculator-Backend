package com.distance.distancecalculator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Returned from signup and login. The app should store {@code token} and send it
 * as {@code Authorization: Bearer <token>} on every protected request.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;

    @Builder.Default
    private String tokenType = "Bearer";

    /** Token lifetime in milliseconds. */
    private long expiresIn;

    private Long userId;
    private String name;
    private String email;
}
