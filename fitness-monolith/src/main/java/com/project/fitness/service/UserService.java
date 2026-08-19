package com.project.fitness.service;

import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.model.User;

public interface UserService {

    UserResponse registerUser(RegisterRequest user);

}
