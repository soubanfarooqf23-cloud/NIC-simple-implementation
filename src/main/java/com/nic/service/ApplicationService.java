package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final ProcessingQueueRepository queueRepository;
    private final UserRepository userRepository;
    
    @Transactional
    public ApplicationInfo createApplication(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        ApplicationInfo app = new ApplicationInfo();
        app.setUser(user);
        app = applicationRepository.save(app);
        
        ProcessingQueue queue = new ProcessingQueue();
        queue.setApplication(app);
        queue.setStatus(ProcessingQueue.QueueStatus.IN_QUEUE);
        queue.setStage("SUBMITTED");
        queueRepository.save(queue);
        
        return app;
    }
    
    public List<ApplicationInfo> getUserApplications(Long userId) {
        return applicationRepository.findByUser_UserId(userId);
    }
    
    public ApplicationInfo getApplication(Long trackingId) {
        return applicationRepository.findById(trackingId).orElseThrow();
    }
}
