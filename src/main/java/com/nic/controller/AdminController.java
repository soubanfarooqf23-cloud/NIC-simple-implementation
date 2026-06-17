package com.nic.controller;

import com.nic.entity.User;
import com.nic.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;
    
    @PostMapping("/users")
    public User createUser(@RequestBody Map<String, String> data) {
        return userService.createUser(data.get("userName"), data.get("password"));
    }
    
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
    
    @GetMapping("/users/{userId}")
    public User getUser(@PathVariable Long userId) {
        return userService.getUser(userId);
    }
    
    @PutMapping("/users/{userId}/status")
    public void updateStatus(@PathVariable Long userId, @RequestBody Map<String, String> data) {
        userService.updateUserStatus(userId, User.Status.valueOf(data.get("status")));
    }
    
    @PostMapping("/users/{userId}/roles")
    public void assignRole(@PathVariable Long userId, @RequestBody Map<String, Long> data) {
        userService.assignRole(userId, data.get("roleId"));
    }
    
    @DeleteMapping("/users/{userId}/roles/{roleId}")
    public void removeRole(@PathVariable Long userId, @PathVariable Long roleId) {
        userService.removeRole(userId, roleId);
    }
}
