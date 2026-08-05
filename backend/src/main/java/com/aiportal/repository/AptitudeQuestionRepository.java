package com.aiportal.repository;

import com.aiportal.model.AptitudeQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AptitudeQuestionRepository extends JpaRepository<AptitudeQuestion, Long> {
    List<AptitudeQuestion> findByCategory(String category);
    List<AptitudeQuestion> findByCategoryAndDifficulty(String category, String difficulty);
    List<AptitudeQuestion> findByTopic(String topic);
}
