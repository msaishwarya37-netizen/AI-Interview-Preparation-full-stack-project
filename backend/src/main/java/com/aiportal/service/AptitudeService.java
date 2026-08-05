package com.aiportal.service;

import com.aiportal.exception.ResourceNotFoundException;
import com.aiportal.model.AptitudeQuestion;
import com.aiportal.model.AptitudeSubmission;
import com.aiportal.model.User;
import com.aiportal.repository.AptitudeQuestionRepository;
import com.aiportal.repository.AptitudeSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AptitudeService {

    @Autowired
    private AptitudeQuestionRepository aptitudeQuestionRepository;

    @Autowired
    private AptitudeSubmissionRepository aptitudeSubmissionRepository;

    @Autowired
    private StreakService streakService;

    public List<AptitudeQuestion> getQuestions(String category, String difficulty, String topic) {
        if (category != null && difficulty != null) {
            return aptitudeQuestionRepository.findByCategoryAndDifficulty(category, difficulty);
        } else if (category != null) {
            return aptitudeQuestionRepository.findByCategory(category);
        } else if (topic != null) {
            return aptitudeQuestionRepository.findByTopic(topic);
        }
        return aptitudeQuestionRepository.findAll();
    }

    public Map<String, Object> submitAnswer(User user, Long questionId, String selectedOption) {
        AptitudeQuestion question = aptitudeQuestionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Aptitude question not found"));

        boolean isCorrect = question.getCorrectOption().equalsIgnoreCase(selectedOption.trim());

        AptitudeSubmission submission = AptitudeSubmission.builder()
                .user(user)
                .aptitudeQuestion(question)
                .selectedOption(selectedOption)
                .isCorrect(isCorrect)
                .build();

        aptitudeSubmissionRepository.save(submission);

        // Record daily activity to maintain streak!
        streakService.recordUserActivity(user);

        Map<String, Object> response = new HashMap<>();
        response.put("questionId", questionId);
        response.put("selectedOption", selectedOption);
        response.put("correctOption", question.getCorrectOption());
        response.put("isCorrect", isCorrect);
        response.put("explanation", question.getExplanation());

        return response;
    }

    public Map<String, Object> getUserAptitudeStats(User user) {
        Long totalAttempted = aptitudeSubmissionRepository.countByUser(user);
        Long totalCorrect = aptitudeSubmissionRepository.countByUserAndIsCorrectTrue(user);

        double accuracy = totalAttempted > 0 ? (totalCorrect * 100.0) / totalAttempted : 0.0;

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalAttempted", totalAttempted);
        stats.put("totalCorrect", totalCorrect);
        stats.put("accuracyPercentage", Math.round(accuracy * 10.0) / 10.0);

        return stats;
    }
}
