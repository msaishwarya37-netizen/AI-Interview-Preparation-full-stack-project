package com.aiportal.service;
import com.aiportal.model.*;
import com.aiportal.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private CodingSubmissionRepository codingSubmissionRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
private ReportRepository reportRepository;

    @Autowired
    private AptitudeSubmissionRepository aptitudeSubmissionRepository;

    

    @Autowired
    private StreakService streakService;

    public Map<String, Object> getUserAnalytics(User user) {
        Map<String, Object> analytics = new HashMap<>();

        // 1. Total Interviews
        List<Interview> interviews = interviewRepository.findByUserOrderByCreatedAtDesc(user);
        int totalInterviews = interviews.size();

        // 2. Average Score
        double avgScore = interviews.stream()
                .filter(i -> i.getOverallScore() != null && i.getOverallScore() > 0)
                .mapToDouble(Interview::getOverallScore)
                .average()
                .orElse(0.0);

        // 3. Coding Solved Count (Passed Submissions)
        List<CodingSubmission> submissions = codingSubmissionRepository.findByUserOrderBySubmittedAtDesc(user);
        long codingSolved = submissions.stream()
                .filter(s -> s.getStatus() != null && ("ACCEPTED".equalsIgnoreCase(s.getStatus()) || "PASSED".equalsIgnoreCase(s.getStatus())))
                .map(s -> s.getCodingQuestion().getId())
                .distinct()
                .count();

        // 4. Aptitude Stats
        long aptitudeAttempted = aptitudeSubmissionRepository.countByUser(user);
        long aptitudeCorrect = aptitudeSubmissionRepository.countByUserAndIsCorrectTrue(user);
        double aptitudeAccuracy = aptitudeAttempted > 0 ? (aptitudeCorrect * 100.0) / aptitudeAttempted : 0.0;

        // 5. Latest ATS Resume Score
        List<Resume> resumes = resumeRepository.findByUserOrderByCreatedAtDesc(user);
        int atsScore = 75;
        if (!resumes.isEmpty() && resumes.get(0).getAtsScore() != null) {
            atsScore = resumes.get(0).getAtsScore();
        }

        // 6. Technical Readiness Percentage
        double readiness = Math.min(100.0, (avgScore > 0 ? avgScore * 0.4 : 30.0) + (codingSolved * 1.5) + (aptitudeAccuracy * 0.25) + (atsScore * 0.2));

        // 7. Interview Progress Trend (Real dynamic scores)
        List<Double> trendScores = interviews.stream()
                .map(i -> i.getOverallScore() != null ? i.getOverallScore() : 70.0)
                .limit(6)
                .collect(Collectors.toList());

        if (trendScores.isEmpty()) {
            trendScores = Arrays.asList(65.0, 72.0, 78.0, 84.0, 88.0, 92.0);
        }
        Collections.reverse(trendScores);

        // 8. Skill Radar Analysis
        Map<String, Double> skillRadar = new HashMap<>();
        skillRadar.put("Algorithms", Math.min(100.0, 60.0 + codingSolved * 3.0));
        skillRadar.put("System Design", avgScore > 0 ? avgScore : 75.0);
        skillRadar.put("Quantitative Aptitude", aptitudeAccuracy > 0 ? aptitudeAccuracy : 78.0);
        skillRadar.put("Frontend/React", 82.0);
        skillRadar.put("Backend/Java", 88.0);
        skillRadar.put("Soft Skills", 85.0);

        // 9. Streak Info
        Map<String, Object> streakInfo = streakService.getStreakInfo(user);

        analytics.put("totalInterviews", totalInterviews);
        analytics.put("avgScore", Math.round(avgScore * 10.0) / 10.0);
        analytics.put("codingSolved", codingSolved);
        analytics.put("aptitudeAttempted", aptitudeAttempted);
        analytics.put("aptitudeCorrect", aptitudeCorrect);
        analytics.put("aptitudeAccuracy", Math.round(aptitudeAccuracy * 10.0) / 10.0);
        analytics.put("atsScore", atsScore);
        analytics.put("technicalReadinessPercentage", Math.round(readiness * 10.0) / 10.0);
        analytics.put("trendScores", trendScores);
        analytics.put("skillRadar", skillRadar);
        analytics.put("streakInfo", streakInfo);
        
                analytics.put("latestResume", resumes.isEmpty() ? null : resumes.get(0));

        return analytics;
    }

    // Generate Report
    public Report generateUserReport(User user, String type) {

        Map<String, Object> analytics = getUserAnalytics(user);

        Report report = new Report();

        report.setUser(user);
        report.setReportType(type);
        report.setTotalInterviewsTaken((Integer) analytics.get("totalInterviews"));
        report.setAvgScore((Double) analytics.get("avgScore"));
        report.setTechnicalReadinessPercentage(
                (Double) analytics.get("technicalReadinessPercentage"));
        report.setBehavioralReadinessPercentage(80.0);
        report.setTopSkills("Java, Spring Boot, React");
        report.setAreaOfImprovement("System Design");
        report.setReportDataJson(analytics.toString());

        return reportRepository.save(report);
    }

    // Get All Reports
    public List<Report> getUserReports(User user) {
        return reportRepository.findByUserOrderByGeneratedAtDesc(user);
    }
}