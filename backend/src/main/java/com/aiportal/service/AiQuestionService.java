package com.aiportal.service;

import com.aiportal.model.Question;
import com.aiportal.payload.AiQuestionRequest;
import com.aiportal.payload.AiQuestionResponse;
import com.aiportal.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AiQuestionService {

    @Autowired
    private GeminiAiService geminiAiService;

    @Autowired
    private QuestionRepository questionRepository;

    public AiQuestionResponse generateQuestions(AiQuestionRequest request) {
        List<Map<String, String>> rawQuestions = geminiAiService.generateQuestions(
                request.getCategory(),
                request.getDifficulty(),
                request.getTargetRole(),
                request.getTargetCompany(),
                request.getQuestionCount() != null ? request.getQuestionCount() : 5
        );

        List<AiQuestionResponse.QuestionItem> items = new ArrayList<>();
        for (Map<String, String> raw : rawQuestions) {
            Question q = Question.builder()
                    .category(request.getCategory())
                    .difficulty(request.getDifficulty())
                    .questionText(raw.get("questionText"))
                    .idealAnswer(raw.get("idealAnswer"))
                    .keyPoints(raw.get("keyPoints"))
                    .isSaved(false)
                    .build();
            Question saved = questionRepository.save(q);

            items.add(AiQuestionResponse.QuestionItem.builder()
                    .id(saved.getId())
                    .questionText(saved.getQuestionText())
                    .idealAnswer(saved.getIdealAnswer())
                    .keyPoints(saved.getKeyPoints())
                    .build());
        }

        return AiQuestionResponse.builder()
                .category(request.getCategory())
                .difficulty(request.getDifficulty())
                .targetRole(request.getTargetRole())
                .targetCompany(request.getTargetCompany())
                .questions(items)
                .build();
    }

    public List<Question> getSavedQuestions() {
        return questionRepository.findByIsSavedTrue();
    }

    public Question toggleSaveQuestion(Long questionId) {
        Question q = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        q.setIsSaved(!q.getIsSaved());
        return questionRepository.save(q);
    }
}
