package com.nic.controller;

import com.nic.entity.*;
import com.nic.repository.*;
import com.nic.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/review")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;
    private final ApplicationRepository applicationRepository;
    private final DemographicRepository demographicRepository;
    private final AddressRepository addressRepository;
    private final PictureRepository pictureRepository;
    
    @GetMapping("/queue")
    public List<ApplicationInfo> getQueue() {
        return reviewService.getQueue();
    }
    
    @GetMapping("/{trackingId}")
    public Map<String, Object> getApplication(@PathVariable Long trackingId) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        Map<String, Object> result = new HashMap<>();
        result.put("application", app);
        
        demographicRepository.findByApplication_TrackingId(trackingId)
            .ifPresent(d -> result.put("demographic", d));
        addressRepository.findByApplication_TrackingId(trackingId)
            .ifPresent(a -> result.put("address", a));
        pictureRepository.findByApplication_TrackingId(trackingId)
            .ifPresent(p -> result.put("picture", true));
        
        return result;
    }
    
    @PostMapping("/{trackingId}/approve")
    public void approve(@PathVariable Long trackingId) {
        reviewService.approveApplication(trackingId);
    }
    
    @PostMapping("/{trackingId}/reject")
    public void reject(@PathVariable Long trackingId) {
        reviewService.rejectApplication(trackingId);
    }
}
