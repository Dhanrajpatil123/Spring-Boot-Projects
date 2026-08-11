package com.shopsphere.service;

import com.shopsphere.dto.request.RegisterUserRequest;
import com.shopsphere.dto.response.UserResponse;

public interface UserService {

    UserResponse registerUser(RegisterUserRequest request);

}
