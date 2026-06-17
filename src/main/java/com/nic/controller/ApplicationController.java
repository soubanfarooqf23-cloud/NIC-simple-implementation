package com.nic.controller;

import com.nic.entity.ApplicationInfo;
import com.nic.entity.User;
import com.nic.repository.UserRepository;
import com.nic.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;
    private final UserRepository userRepository;
    
    @PostMapping
    public ApplicationInfo createApplication(Authentication auth) {
        User user = userRepository.findByUserName(auth.getName()).orElseThrow();
        return applicationService.createApplication(user.getUserId());
    }
    
    @GetMapping("/my")
    public List<ApplicationInfo> getMyApplications(Authentication auth) {
        User user = userRepository.findByUserName(auth.getName()).orElseThrow();
        return applicationService.getUserApplications(user.getUserId());
    }
    
    @GetMapping("/{trackingId}")
    public ApplicationInfo getApplication(@PathVariable Long trackingId) {
        return applicationService.getApplication(trackingId);
    }
}
