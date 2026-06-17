package com.nic.repository;

import com.nic.entity.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PictureRepository extends JpaRepository<Picture, Long> {
    Optional<Picture> findByApplication_TrackingId(Long trackingId);
}
