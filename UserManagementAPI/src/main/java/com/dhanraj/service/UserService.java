package com.dhanraj.service;

import com.dhanraj.model.User;
import java.util.List;

public interface UserService {
    User registerUser(User user);
    List<User> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);
}
