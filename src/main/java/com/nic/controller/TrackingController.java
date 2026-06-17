package com.nic.controller;

import com.nic.entity.ApplicationInfo;
import com.nic.entity.Person;
import com.nic.entity.ProcessingQueue;
import com.nic.repository.ApplicationRepository;
import com.nic.repository.PersonRepository;
import com.nic.repository.ProcessingQueueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/tracking/{trackingId}")
@RequiredArgsConstructor
public class TrackingController {
    private final ApplicationRepository applicationRepository;
    private final ProcessingQueueRepository queueRepository;
    private final PersonRepository personRepository;
    
    @GetMapping
    public Map<String, Object> getTracking(@PathVariable Long trackingId) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        
        Map<String, Object> result = new HashMap<>();
        result.put("trackingId", trackingId);
        result.put("status", app.getStatus());
        result.put("stage", queue.getStage());
        result.put("queueStatus", queue.getStatus());
        result.put("createdAt", app.getCreatedAt());
        
        // Show NIC only if PRINTING or APPROVED
        if ("PRINTING".equals(queue.getStage()) || app.getStatus() == ApplicationInfo.AppStatus.APPROVED) {
            personRepository.findByUser_UserId(app.getUser().getUserId())
                .stream()
                .findFirst()
                .ifPresent(person -> result.put("nicNumber", person.getGenerateNum()));
        }
        
        return result;
    }
    
    @GetMapping("/status")
    public Map<String, String> getStatus(@PathVariable Long trackingId) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        
        Map<String, String> result = new HashMap<>();
        result.put("status", app.getStatus().toString());
        result.put("stage", queue.getStage());
        return result;
    }
}
