package com.aiportal.repository;

import com.aiportal.model.Answer;
import com.aiportal.model.Interview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByInterview(Interview interview);
    Optional<Answer> findByInterviewIdAndQuestionId(Long interviewId, Long questionId);
}
