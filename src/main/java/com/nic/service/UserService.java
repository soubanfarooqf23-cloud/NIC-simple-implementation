package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Transactional
    public User createUser(String userName, String password) {
        User user = new User();
        user.setUserName(userName);
        user.setPassword(passwordEncoder.encode(password));
        return userRepository.save(user);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public User getUser(Long userId) {
        return userRepository.findById(userId).orElseThrow();
    }
    
    @Transactional
    public void updateUserStatus(Long userId, User.Status status) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setStatus(status);
        userRepository.save(user);
    }
    
    @Transactional
    public void assignRole(Long userId, Long roleId) {
        User user = userRepository.findById(userId).orElseThrow();
        Role role = roleRepository.findById(roleId).orElseThrow();
        user.getRoles().add(role);
        userRepository.save(user);
    }
    
    @Transactional
    public void removeRole(Long userId, Long roleId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.getRoles().removeIf(role -> role.getRoleId().equals(roleId));
        userRepository.save(user);
    }
}
