package com.ecommerce.api.service;

import com.ecommerce.api.dto.request.RegisterRequestDTO;
import com.ecommerce.api.dto.response.UserResponseDTO;

public interface AuthService {

    /** Registers a new user with role USER and encodes their password. */
    UserResponseDTO register(RegisterRequestDTO request);

    /**
     * Called after Spring Security has already authenticated the request
     * (via the Basic Auth header on /api/auth/login). Simply resolves and
     * returns the currently authenticated user; the session/cookie itself
     * is established by the security filter chain, not by this method.
     */
    UserResponseDTO getCurrentUser();
}
