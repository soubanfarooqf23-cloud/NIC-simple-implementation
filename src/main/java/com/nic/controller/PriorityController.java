package com.nic.controller;

import com.nic.entity.Priority;
import com.nic.repository.PriorityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/priorities")
@RequiredArgsConstructor
public class PriorityController {
    private final PriorityRepository priorityRepository;
    
    @GetMapping
    public List<Priority> getPriorities() {
        return priorityRepository.findAll();
    }
}
