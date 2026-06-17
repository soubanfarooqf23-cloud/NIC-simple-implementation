package com.nic.controller;

import com.nic.service.NicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/nic/{trackingId}")
@RequiredArgsConstructor
public class NicController {
    private final NicService nicService;
    
    @PostMapping("/generate")
    public Map<String, String> generateNic(@PathVariable Long trackingId) {
        String nic = nicService.generateNic(trackingId);
        return Map.of("nicNumber", nic);
    }
    
    @PostMapping("/close")
    public void closeApplication(@PathVariable Long trackingId) {
        nicService.closeApplication(trackingId);
    }
}
