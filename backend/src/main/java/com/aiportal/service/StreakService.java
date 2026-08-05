package com.aiportal.service;

import com.aiportal.model.User;
import com.aiportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class StreakService {

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public User recordUserActivity(User user) {
        LocalDate today = LocalDate.now();
        LocalDate lastActive = user.getLastActiveDate();

        if (lastActive == null) {
            user.setCurrentStreak(1);
            user.setMaxStreak(1);
            user.setLastActiveDate(today);
        } else if (lastActive.equals(today)) {
            // Already recorded activity for today
            return user;
        } else if (lastActive.equals(today.minusDays(1))) {
            // Active consecutive day! Increment streak
            int newStreak = (user.getCurrentStreak() != null ? user.getCurrentStreak() : 0) + 1;
            user.setCurrentStreak(newStreak);
            int max = user.getMaxStreak() != null ? user.getMaxStreak() : 0;
            if (newStreak > max) {
                user.setMaxStreak(newStreak);
            }
            user.setLastActiveDate(today);
        } else {
            // Streak broken, reset to 1
            user.setCurrentStreak(1);
            if (user.getMaxStreak() == null || user.getMaxStreak() < 1) {
                user.setMaxStreak(1);
            }
            user.setLastActiveDate(today);
        }

        return userRepository.save(user);
    }

    public Map<String, Object> getStreakInfo(User user) {
        Map<String, Object> info = new HashMap<>();
        LocalDate today = LocalDate.now();
        LocalDate lastActive = user.getLastActiveDate();

        int currentStreak = user.getCurrentStreak() != null ? user.getCurrentStreak() : 0;
        int maxStreak = user.getMaxStreak() != null ? user.getMaxStreak() : 0;

        // Check if streak was broken (missed yesterday)
        if (lastActive != null && !lastActive.equals(today) && !lastActive.equals(today.minusDays(1))) {
            currentStreak = 0;
        }

        info.put("currentStreak", currentStreak);
        info.put("maxStreak", maxStreak);
        info.put("isActiveToday", today.equals(lastActive));
        info.put("lastActiveDate", lastActive != null ? lastActive.toString() : null);

        return info;
    }
}
