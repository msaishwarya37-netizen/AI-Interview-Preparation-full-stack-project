package com.aiportal.controller;
import java.io.IOException;
import com.aiportal.model.Resume;
import com.aiportal.model.User;
import com.aiportal.payload.MessageResponse;
import com.aiportal.security.UserDetailsImpl;
import com.aiportal.service.ResumeService;
import com.aiportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/resumes")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private UserService userService;

    @PostMapping("/upload")
public ResponseEntity<Resume> uploadResume(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @RequestParam("file") MultipartFile file) throws IOException {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(resumeService.uploadAndParseResume(user, file));
    }

    @GetMapping
    public ResponseEntity<List<Resume>> getUserResumes(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getUserByEmail(userDetails.getEmail());
        return ResponseEntity.ok(resumeService.getUserResumes(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteResume(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @PathVariable Long id) {
        User user = userService.getUserByEmail(userDetails.getEmail());
       resumeService.deleteResume(id);
        return ResponseEntity.ok(new MessageResponse("Resume deleted successfully"));
    }
}
