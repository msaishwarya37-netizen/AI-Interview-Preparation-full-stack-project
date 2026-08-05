package com.aiportal.repository;

import com.aiportal.model.CodingQuestion;
import com.aiportal.model.CodingSubmission;
import com.aiportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CodingSubmissionRepository extends JpaRepository<CodingSubmission, Long> {
    List<CodingSubmission> findByUserOrderBySubmittedAtDesc(User user);
    List<CodingSubmission> findByUserAndCodingQuestionOrderBySubmittedAtDesc(User user, CodingQuestion codingQuestion);
    Long countByUserAndStatus(User user, String status);
}
