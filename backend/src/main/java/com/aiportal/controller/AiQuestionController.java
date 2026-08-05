package com.aiportal.controller;

import com.aiportal.model.Question;
import com.aiportal.payload.AiQuestionRequest;
import com.aiportal.payload.AiQuestionResponse;
import com.aiportal.service.AiQuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/ai/questions")
public class AiQuestionController {

    @Autowired
    private AiQuestionService aiQuestionService;

    @PostMapping("/generate")
    public ResponseEntity<AiQuestionResponse> generateQuestions(@Valid @RequestBody AiQuestionRequest request) {
        return ResponseEntity.ok(aiQuestionService.generateQuestions(request));
    }

    @GetMapping("/saved")
    public ResponseEntity<List<Question>> getSavedQuestions() {
        return ResponseEntity.ok(aiQuestionService.getSavedQuestions());
    }

    @PostMapping("/{id}/toggle-save")
    public ResponseEntity<Question> toggleSave(@PathVariable Long id) {
        return ResponseEntity.ok(aiQuestionService.toggleSaveQuestion(id));
    }
}
