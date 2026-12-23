
package com.example.user_management.service;

import com.example.user_management.entity.User;
import com.example.user_management.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    // Get all users
    public List<User> getAllUsers() {
        return userMapper.findAll();
    }

    // Get user by ID
    public User getUserById(Integer id) {
        return userMapper.findById(id);
    }

    // Add a new user
    public int addUser(User user) {
        return userMapper.insert(user);
    }

    // Update user information
    public int updateUser(User user) {
        return userMapper.update(user);
    }

    // Delete a user
    public int deleteUser(Integer id) {
        return userMapper.delete(id);
    }
}
