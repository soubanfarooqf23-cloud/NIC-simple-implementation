package com.nic.controller;

import com.nic.entity.Demographic;
import com.nic.service.DemographicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications/{trackingId}/demographic")
@RequiredArgsConstructor
public class DemographicController {
    private final DemographicService demographicService;
    
    @PostMapping
    public void submitDemographic(@PathVariable Long trackingId, @RequestBody Demographic demographic) {
        demographicService.submitDemographic(trackingId, demographic);
    }
    
    @GetMapping
    public Demographic getDemographic(@PathVariable Long trackingId) {
        return demographicService.getDemographic(trackingId);
    }
}
