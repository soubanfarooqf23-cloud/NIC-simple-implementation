package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class NicService {
    private final PersonRepository personRepository;
    private final ApplicationRepository applicationRepository;
    private final DemographicRepository demographicRepository;
    private final ProcessingQueueRepository queueRepository;
    
    @Transactional
    public String generateNic(Long trackingId) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        Demographic demo = demographicRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        
        Person person = new Person();
        person.setUser(app.getUser());
        person.setFirstName(demo.getFirstName());
        person.setLastName(demo.getLastName());
        person.setDateOfBirth(demo.getDateOfBirth());
        person.setGender(demo.getGender());
        person.setMotherName(demo.getMotherName());
        person.setFatherName(demo.getFatherName());
        person.setGenerateNum(generateUniqueNic());
        personRepository.save(person);
        
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStatus(ProcessingQueue.QueueStatus.PRINTING);
        queue.setStage("PRINTING");
        queueRepository.save(queue);
        
        return person.getGenerateNum();
    }
    
    @Transactional
    public void closeApplication(Long trackingId) {
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStatus(ProcessingQueue.QueueStatus.CLOSURE);
        queue.setStage("CLOSURE");
        queueRepository.save(queue);
    }
    
    private String generateUniqueNic() {
        Random random = new Random();
        String nic;
        boolean exists;
        do {
            nic = String.format("%011d", random.nextLong(100000000000L));
            String finalNic = nic;
            exists = personRepository.findAll().stream().anyMatch(p -> finalNic.equals(p.getGenerateNum()));
        } while (exists);
        return nic;
    }
}
