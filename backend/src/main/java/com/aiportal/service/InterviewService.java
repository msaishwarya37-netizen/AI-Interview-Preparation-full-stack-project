package com.aiportal.service;

import com.aiportal.exception.ResourceNotFoundException;
import com.aiportal.model.*;
import com.aiportal.payload.AnswerEvaluationResponse;
import com.aiportal.payload.StartInterviewRequest;
import com.aiportal.payload.SubmitAnswerRequest;
import com.aiportal.repository.AnswerRepository;
import com.aiportal.repository.InterviewRepository;
import com.aiportal.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private GeminiAiService geminiAiService;

    @Autowired
    private StreakService streakService;

    @Transactional
    public Interview startInterview(User user, StartInterviewRequest request) {
        // Record streak activity
        streakService.recordUserActivity(user);

        Interview interview = Interview.builder()
                .user(user)
                .title(request.getTitle())
                .category(request.getCategory())
                .difficulty(request.getDifficulty())
                .targetCompany(request.getTargetCompany())
                .durationMinutes(request.getDurationMinutes())
                .totalQuestions(request.getTotalQuestions())
                .status("IN_PROGRESS")
                .overallScore(0.0)
                .build();

        Interview savedInterview = interviewRepository.save(interview);

        // Generate questions via AI and attach
        List<Map<String, String>> rawQs = geminiAiService.generateQuestions(
                request.getCategory(),
                request.getDifficulty(),
                user.getTargetRole(),
                request.getTargetCompany(),
                request.getTotalQuestions()
        );

        for (Map<String, String> raw : rawQs) {
            Question q = Question.builder()
                    .interview(savedInterview)
                    .category(request.getCategory())
                    .difficulty(request.getDifficulty())
                    .questionText(raw.get("questionText"))
                    .idealAnswer(raw.get("idealAnswer"))
                    .keyPoints(raw.get("keyPoints"))
                    .build();
            questionRepository.save(q);
        }

        return savedInterview;
    }

    @Transactional
    public AnswerEvaluationResponse submitAnswer(User user, SubmitAnswerRequest request) {
        Interview interview = interviewRepository.findById(request.getInterviewId())
                .orElseThrow(() -> new ResourceNotFoundException("Interview session not found"));

        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        Map<String, Object> eval = geminiAiService.evaluateAnswer(
                question.getQuestionText(),
                question.getIdealAnswer(),
                request.getUserAnswer()
        );

        Answer answer = answerRepository.findByInterviewIdAndQuestionId(interview.getId(), question.getId())
                .orElse(Answer.builder().interview(interview).question(question).build());

        answer.setUserAnswer(request.getUserAnswer());
        answer.setVoiceAudioUrl(request.getVoiceAudioUrl());
        answer.setScore((Double) eval.get("score"));
        answer.setTechnicalAccuracy((Double) eval.get("technicalAccuracy"));
        answer.setClarityScore((Double) eval.get("clarityScore"));
        answer.setAiFeedback((String) eval.get("aiFeedback"));
        answer.setStrengths((String) eval.get("strengths"));
        answer.setWeaknesses((String) eval.get("weaknesses"));
        answer.setImprovementTips((String) eval.get("improvementTips"));

        Answer savedAnswer = answerRepository.save(answer);

        return AnswerEvaluationResponse.builder()
                .answerId(savedAnswer.getId())
                .questionId(question.getId())
                .score(savedAnswer.getScore())
                .technicalAccuracy(savedAnswer.getTechnicalAccuracy())
                .clarityScore(savedAnswer.getClarityScore())
                .aiFeedback(savedAnswer.getAiFeedback())
                .strengths(savedAnswer.getStrengths())
                .weaknesses(savedAnswer.getWeaknesses())
                .improvementTips(savedAnswer.getImprovementTips())
                .build();
    }

    @Transactional
    public Interview finishInterview(Long interviewId) {
        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview session not found"));

        List<Answer> answers = answerRepository.findByInterview(interview);
        double totalScore = 0.0;
        for (Answer a : answers) {
            totalScore += a.getScore();
        }

        double avgScore = answers.isEmpty() ? 0.0 : totalScore / answers.size();
        interview.setOverallScore(avgScore);
        interview.setStatus("COMPLETED");
        interview.setCompletedAt(LocalDateTime.now());
        interview.setFeedbackSummary(String.format("Interview completed with an overall score of %.1f/100 across %d questions.", avgScore, answers.size()));

        return interviewRepository.save(interview);
    }

    public List<Interview> getUserInterviews(User user) {
        return interviewRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public Interview getInterviewDetails(Long interviewId) {
        return interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found"));
    }

    public List<Question> getInterviewQuestions(Long interviewId) {
        Interview interview = getInterviewDetails(interviewId);
        return questionRepository.findByInterview(interview);
    }

    public List<Answer> getInterviewAnswers(Long interviewId) {
        Interview interview = getInterviewDetails(interviewId);
        return answerRepository.findByInterview(interview);
    }
}
