package com.aiportal.controller;

import com.aiportal.model.CodingQuestion;
import com.aiportal.model.CodingSubmission;
import com.aiportal.model.User;
import com.aiportal.payload.CodeExecutionResult;
import com.aiportal.payload.CodeSubmissionRequest;
import com.aiportal.security.UserDetailsImpl;
import com.aiportal.service.CodingPracticeService;
import com.aiportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/coding")
public class CodingPracticeController {

    @Autowired
    private CodingPracticeService codingPracticeService;

    @Autowired
    private UserService userService;

    @GetMapping("/questions")
    public ResponseEntity<List<CodingQuestion>> getQuestions(
            @RequestParam(required = false) String topic,
            @RequestParam(required = false) String difficulty) {
        return ResponseEntity.ok(codingPracticeService.getAllQuestions(topic, difficulty));
    }

    @GetMapping("/questions/{slug}")
    public ResponseEntity<CodingQuestion> getQuestionBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(codingPracticeService.getQuestionBySlug(slug));
    }

    @PostMapping("/submit")
    public ResponseEntity<CodeExecutionResult> submitCode(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Valid @RequestBody CodeSubmissionRequest request) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(codingPracticeService.submitCode(user, request));
    }

    @GetMapping("/submissions")
    public ResponseEntity<List<CodingSubmission>> getUserSubmissions(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(codingPracticeService.getUserSubmissions(user));
    }
}
