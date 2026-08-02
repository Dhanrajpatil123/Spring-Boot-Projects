package com.extraTech.spring_security_10.serviceImple;

import com.extraTech.spring_security_10.dto.LoginRequest;
import com.extraTech.spring_security_10.dto.RegisterRequest;
import com.extraTech.spring_security_10.model.User;
import com.extraTech.spring_security_10.repository.UserRepository;
import com.extraTech.spring_security_10.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;



    @Override
    public String registerUser(RegisterRequest registerRequest) {

        if (this.userRepository.findByEmail(registerRequest.getEmail()).isPresent()){
            throw  new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .fullName(registerRequest.getFullName())
                .email(registerRequest.getEmail())
                .password(registerRequest.getPassword())
                .role(registerRequest.getRole())
                .build();

        this.userRepository.save(user);

        return "Register Successfully " + user.getEmail();
    }


    @Override
    public String loginUser(LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmail(),
                    loginRequest.getPassword()
            )
        );

        if (authentication.isAuthenticated()) {
            return "Login Successfully " + authentication.getName();
        }

        return "Login Failed";
    }
}
