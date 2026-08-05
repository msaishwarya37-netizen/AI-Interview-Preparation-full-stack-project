package com.aiportal.controller;

import com.aiportal.model.AptitudeQuestion;
import com.aiportal.model.User;
import com.aiportal.security.UserDetailsImpl;
import com.aiportal.service.AptitudeService;
import com.aiportal.service.StreakService;
import com.aiportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/aptitude")
public class AptitudeController {

    @Autowired
    private AptitudeService aptitudeService;

    @Autowired
    private UserService userService;

    @Autowired
    private StreakService streakService;

    @GetMapping("/questions")
    public ResponseEntity<List<AptitudeQuestion>> getQuestions(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) String topic) {
        return ResponseEntity.ok(aptitudeService.getQuestions(category, difficulty, topic));
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, Object>> submitAnswer(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody Map<String, Object> payload) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        Long questionId = Long.parseLong(payload.get("questionId").toString());
        String selectedOption = payload.get("selectedOption").toString();
        return ResponseEntity.ok(aptitudeService.submitAnswer(user, questionId, selectedOption));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(aptitudeService.getUserAptitudeStats(user));
    }

    @GetMapping("/streak")
    public ResponseEntity<Map<String, Object>> getStreak(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(streakService.getStreakInfo(user));
    }
}
