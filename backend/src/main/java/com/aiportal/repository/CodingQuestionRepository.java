package com.aiportal.repository;

import com.aiportal.model.CodingQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CodingQuestionRepository extends JpaRepository<CodingQuestion, Long> {
    Optional<CodingQuestion> findBySlug(String slug);
    List<CodingQuestion> findByTopic(String topic);
    List<CodingQuestion> findByDifficulty(String difficulty);
    List<CodingQuestion> findByTopicAndDifficulty(String topic, String difficulty);
}
