package com.aiportal.controller;

import com.aiportal.model.Answer;
import com.aiportal.model.Interview;
import com.aiportal.model.Question;
import com.aiportal.model.User;
import com.aiportal.payload.AnswerEvaluationResponse;
import com.aiportal.payload.StartInterviewRequest;
import com.aiportal.payload.SubmitAnswerRequest;
import com.aiportal.security.UserDetailsImpl;
import com.aiportal.service.InterviewService;
import com.aiportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @Autowired
    private UserService userService;

    @PostMapping("/start")
    public ResponseEntity<Interview> startInterview(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody StartInterviewRequest request) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(interviewService.startInterview(user, request));
    }

    @PostMapping("/submit-answer")
    public ResponseEntity<AnswerEvaluationResponse> submitAnswer(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody SubmitAnswerRequest request) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(interviewService.submitAnswer(user, request));
    }

    @PostMapping("/{id}/finish")
    public ResponseEntity<Interview> finishInterview(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.finishInterview(id));
    }

    @GetMapping
    public ResponseEntity<List<Interview>> getUserInterviews(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(interviewService.getUserInterviews(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Interview> getInterviewDetails(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.getInterviewDetails(id));
    }

    @GetMapping("/{id}/questions")
    public ResponseEntity<List<Question>> getInterviewQuestions(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.getInterviewQuestions(id));
    }

    @GetMapping("/{id}/answers")
    public ResponseEntity<List<Answer>> getInterviewAnswers(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.getInterviewAnswers(id));
    }
}
