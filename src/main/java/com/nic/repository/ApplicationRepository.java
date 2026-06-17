package com.nic.repository;

import com.nic.entity.ApplicationInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<ApplicationInfo, Long> {
    List<ApplicationInfo> findByUser_UserId(Long userId);
}
