package com.aiportal.repository;

import com.aiportal.model.Interview;
import com.aiportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterviewRepository extends JpaRepository<Interview, Long> {
    List<Interview> findByUserOrderByCreatedAtDesc(User user);
    List<Interview> findTop5ByUserOrderByCreatedAtDesc(User user);
    Long countByUser(User user);

    @Query("SELECT AVG(i.overallScore) FROM Interview i WHERE i.user = :user AND i.status = 'COMPLETED'")
    Double calculateAvgScoreByUser(User user);
}
