package com.aiportal.repository;

import com.aiportal.model.Interview;
import com.aiportal.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByInterview(Interview interview);
    List<Question> findByCategoryAndDifficulty(String category, String difficulty);
    List<Question> findByIsSavedTrue();
}
