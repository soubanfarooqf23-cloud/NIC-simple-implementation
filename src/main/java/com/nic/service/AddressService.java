package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final ApplicationRepository applicationRepository;
    private final ProcessingQueueRepository queueRepository;
    
    @Transactional
    public void submitAddress(Long trackingId, Address address) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        address.setApplication(app);
        addressRepository.save(address);
        
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStage("ADDRESS_SUBMITTED");
        queueRepository.save(queue);
    }
    
    public Address getAddress(Long trackingId) {
        return addressRepository.findByApplication_TrackingId(trackingId).orElseThrow();
    }
}
