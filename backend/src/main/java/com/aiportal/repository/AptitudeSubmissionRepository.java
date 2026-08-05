package com.aiportal.repository;

import com.aiportal.model.AptitudeSubmission;
import com.aiportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AptitudeSubmissionRepository extends JpaRepository<AptitudeSubmission, Long> {
    List<AptitudeSubmission> findByUserOrderBySubmittedAtDesc(User user);
    Long countByUserAndIsCorrectTrue(User user);
    Long countByUser(User user);
}
