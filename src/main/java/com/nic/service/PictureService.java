package com.nic.service;

import com.nic.entity.*;
import com.nic.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PictureService {
    private final PictureRepository pictureRepository;
    private final ApplicationRepository applicationRepository;
    private final ProcessingQueueRepository queueRepository;
    
    @Transactional
    public void uploadPicture(Long trackingId, byte[] content) {
        ApplicationInfo app = applicationRepository.findById(trackingId).orElseThrow();
        
        Picture picture = new Picture();
        picture.setApplication(app);
        picture.setPictureContent(content);
        pictureRepository.save(picture);
        
        app.setStatus(ApplicationInfo.AppStatus.PROCESSING);
        applicationRepository.save(app);
        
        ProcessingQueue queue = queueRepository.findByApplication_TrackingId(trackingId).orElseThrow();
        queue.setStatus(ProcessingQueue.QueueStatus.PROCESSING);
        queue.setStage("PICTURE_SUBMITTED");
        queueRepository.save(queue);
    }
    
    public Picture getPicture(Long trackingId) {
        return pictureRepository.findByApplication_TrackingId(trackingId).orElseThrow();
    }
}
