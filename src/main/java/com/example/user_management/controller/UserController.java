
package com.example.user_management.controller;

import com.example.user_management.entity.User;
import com.example.user_management.service.UserService;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // USER and ADMIN can view all users
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // USER and ADMIN can view a user by ID
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    // Only ADMIN can add users
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public String addUser(@RequestBody User user) {
        userService.addUser(user);
        return "User added successfully";
    }

    // Only ADMIN can update users
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public String updateUser(
            @PathVariable Integer id,
            @RequestBody User user) {

        user.setId(id);
        userService.updateUser(user);
        return "User updated successfully";
    }

    // Only ADMIN can delete users
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}
