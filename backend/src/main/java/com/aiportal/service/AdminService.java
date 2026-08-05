package com.aiportal.service;

import com.aiportal.exception.ResourceNotFoundException;
import com.aiportal.model.User;
import com.aiportal.repository.CodingSubmissionRepository;
import com.aiportal.repository.InterviewRepository;
import com.aiportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private CodingSubmissionRepository submissionRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User toggleBlockUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setIsBlocked(!user.getIsBlocked());
        return userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        userRepository.delete(user);
    }

    public Map<String, Object> getAdminDashboardMetrics() {
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("totalUsers", userRepository.count());
        metrics.put("totalInterviews", interviewRepository.count());
        metrics.put("totalSubmissions", submissionRepository.count());
        metrics.put("activeStudents", userRepository.count() > 0 ? userRepository.count() - 1 : 0);
        return metrics;
    }
}
