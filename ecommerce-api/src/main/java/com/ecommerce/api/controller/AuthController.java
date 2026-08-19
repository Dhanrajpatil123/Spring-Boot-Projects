package com.ecommerce.api.controller;

import com.ecommerce.api.dto.request.RegisterRequestDTO;
import com.ecommerce.api.dto.response.ApiResponse;
import com.ecommerce.api.dto.response.UserResponseDTO;
import com.ecommerce.api.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDTO>> register(@Valid @RequestBody RegisterRequestDTO request) {
        UserResponseDTO user = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(user, "User registered successfully"));
    }

    /**
     * Send this request with an "Authorization: Basic base64(email:password)" header.
     * Spring Security authenticates the request before this method even runs;
     * on success it opens a session and the response carries a session cookie
     * that should be reused (automatically, by Postman/browsers) on later calls.
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponseDTO>> login() {
        UserResponseDTO user = authService.getCurrentUser();
        return ResponseEntity.ok(ApiResponse.success(user, "Login successful"));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(HttpServletRequest request, HttpServletResponse response) {
        new SecurityContextLogoutHandler().logout(request, response, SecurityContextHolder.getContext().getAuthentication());
        return ResponseEntity.ok(ApiResponse.success(null, "Logout successful"));
    }
}
