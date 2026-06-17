package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ApplicationRepository applicationRepository;
    private final ProcessingQueueRepository queueRepository;
    
    public List<ApplicationInfo> getQueue() {
        return applicationRepository.findAll().stream()
            .filter(app -> app.getStatus() == ApplicationInfo.AppStatus.PROCESSING || 
                          app.getStatus() == ApplicationInfo.AppStatus.APPROVED)
            .toList();
    }
    
    @Transactional
    public void approveApplication(Long trackingId) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        app.setStatus(ApplicationInfo.AppStatus.APPROVED);
        applicationRepository.save(app);
        
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStage("REVIEWED");
        queueRepository.save(queue);
    }
    
    @Transactional
    public void rejectApplication(Long trackingId) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        app.setStatus(ApplicationInfo.AppStatus.REJECTED);
        applicationRepository.save(app);
        
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStage("REJECTED");
        queueRepository.save(queue);
    }
}
