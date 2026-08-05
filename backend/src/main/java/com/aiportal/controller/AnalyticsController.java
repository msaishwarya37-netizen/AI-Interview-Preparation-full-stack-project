package com.aiportal.controller;

import com.aiportal.model.Report;
import com.aiportal.model.User;
import com.aiportal.security.UserDetailsImpl;
import com.aiportal.service.AnalyticsService;
import com.aiportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardStats(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getUserByEmail(userDetails.getEmail());
       return ResponseEntity.ok(analyticsService.getUserAnalytics(user));
    }

    @PostMapping("/reports/generate")
public ResponseEntity<Report> generateReport(
        @AuthenticationPrincipal UserDetailsImpl userDetails,
        @RequestParam(defaultValue = "WEEKLY") String type) {

    User user = userService.getUserByEmail(userDetails.getEmail());
    return ResponseEntity.ok(analyticsService.generateUserReport(user, type));
}

@GetMapping("/reports")
public ResponseEntity<List<Report>> getUserReports(
        @AuthenticationPrincipal UserDetailsImpl userDetails) {

    User user = userService.getUserByEmail(userDetails.getEmail());
    return ResponseEntity.ok(analyticsService.getUserReports(user));
}
}
