package com.nic.repository;

import com.nic.entity.Demographic;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface DemographicRepository extends JpaRepository<Demographic, Long> {
    Optional<Demographic> findByApplication_TrackingId(Long trackingId);
    boolean existsByFirstNameAndLastNameAndDateOfBirthAndMotherNameAndFatherName(
        String firstName, String lastName, LocalDate dateOfBirth, String motherName, String fatherName);
}
