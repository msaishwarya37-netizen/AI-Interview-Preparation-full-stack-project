package com.aiportal.service;

import com.aiportal.model.Interview;
import com.aiportal.model.User;
import com.aiportal.payload.StartInterviewRequest;
import com.aiportal.repository.InterviewRepository;
import com.aiportal.repository.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class InterviewServiceTest {

    @Mock
    private InterviewRepository interviewRepository;

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private GeminiAiService geminiAiService;

    @InjectMocks
    private InterviewService interviewService;

    private User sampleUser;

    @BeforeEach
    public void setUp() {
        sampleUser = User.builder()
                .id(1L)
                .email("student@test.com")
                .name("Test Student")
                .targetRole("Backend Engineer")
                .build();
    }

    @Test
    public void testStartInterview_Success() {
        StartInterviewRequest request = new StartInterviewRequest();
        request.setTitle("Java Spring Technical Session");
        request.setCategory("TECHNICAL");
        request.setDifficulty("MEDIUM");
        request.setDurationMinutes(30);
        request.setTotalQuestions(3);

        Interview mockSaved = Interview.builder()
                .id(100L)
                .user(sampleUser)
                .title(request.getTitle())
                .category(request.getCategory())
                .difficulty(request.getDifficulty())
                .build();

        when(interviewRepository.save(any(Interview.class))).thenReturn(mockSaved);
        when(geminiAiService.generateQuestions(any(), any(), any(), any(), anyInt()))
                .thenReturn(List.of(
                        Map.of("questionText", "Q1", "idealAnswer", "A1", "keyPoints", "K1"),
                        Map.of("questionText", "Q2", "idealAnswer", "A2", "keyPoints", "K2")
                ));

        Interview result = interviewService.startInterview(sampleUser, request);

        assertNotNull(result);
        verify(interviewRepository, times(1)).save(any(Interview.class));
        verify(questionRepository, times(2)).save(any());
    }
}
