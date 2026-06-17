package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DemographicService {
    private final DemographicRepository demographicRepository;
    private final ApplicationRepository applicationRepository;
    private final ProcessingQueueRepository queueRepository;
    
    @Transactional
    public void submitDemographic(Long trackingId, Demographic demographic) {
        if (demographicRepository.existsByFirstNameAndLastNameAndDateOfBirthAndMotherNameAndFatherName(
                demographic.getFirstName(), demographic.getLastName(), demographic.getDateOfBirth(),
                demographic.getMotherName(), demographic.getFatherName())) {
            throw new RuntimeException("Record already present");
        }
        
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        demographic.setApplication(app);
        demographicRepository.save(demographic);
        
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStage("DEMOGRAPHIC_SUBMITTED");
        queueRepository.save(queue);
    }
    
    public Demographic getDemographic(Long trackingId) {
        return demographicRepository.findByApplication_TrackingId(trackingId).orElseThrow();
    }
}
