package com.extraSecurity.login_and_signup_with_security.serviceImplementation;


import com.extraSecurity.login_and_signup_with_security.dto.ApiResponse;
import com.extraSecurity.login_and_signup_with_security.dto.LoginRequest;
import com.extraSecurity.login_and_signup_with_security.dto.RegisterRequest;
import com.extraSecurity.login_and_signup_with_security.exception.InvalidCredentialException;
import com.extraSecurity.login_and_signup_with_security.exception.UserAlreadyExistsException;
import com.extraSecurity.login_and_signup_with_security.model.User;
import com.extraSecurity.login_and_signup_with_security.repository.UserRepository;
import com.extraSecurity.login_and_signup_with_security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImplementation implements AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    @Override
    public ApiResponse userLogin(LoginRequest loginRequest) {

        User user = this.userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new InvalidCredentialException("Invalid Email and password"));

        if (!passwordEncoder.matches(loginRequest.getPassword(),  user.getPassword())) {
            throw new InvalidCredentialException("Invalid Email and password");
        }

        return new ApiResponse("Login successfull", true);
    }


    @Override
    public ApiResponse userRegister(RegisterRequest registerRequest) {

        if (this.userRepository.findByEmail(registerRequest.getEmail()).isPresent())
            throw new UserAlreadyExistsException("Email Already Exists");

        User user = User.builder()
                .name(registerRequest.getName())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role("USER")
                .build();

        this.userRepository.save(user);

        System.out.println(user);

        System.out.println("User Saved");

        return new ApiResponse("Registration Successful", true);
    }
}
