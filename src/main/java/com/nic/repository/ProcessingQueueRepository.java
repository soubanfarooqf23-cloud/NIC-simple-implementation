package com.nic.repository;

import com.nic.entity.ProcessingQueue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProcessingQueueRepository extends JpaRepository<ProcessingQueue, Long> {
    Optional<ProcessingQueue> findByApplication_TrackingId(Long trackingId);
}
