package com.project.fitness.service;

import com.project.fitness.Models.Activity;
import com.project.fitness.Models.User;
import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepositiory;
    private final UserRepository userRepository;

    public ActivityResponse trackActivity(ActivityRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()-> new RuntimeException("User with id: "+request.getUserId()+" does not Exists :("));
        Activity activity = Activity.builder()
                .user(user)
                .type(request.getType())
                .caloriesBurned(request.getCaloriesBurned())
                .duration(request.getDuration())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();
        Activity savedActivity = activityRepositiory.save(activity);
        return mapToActivityResponse(savedActivity);
    }

    private ActivityResponse mapToActivityResponse(Activity savedActivity) {
        ActivityResponse response = ActivityResponse.builder()
                .id(savedActivity.getId())
                .userId(savedActivity.getUser().getId())
                .type(savedActivity.getType())
                .additinalMetrics(savedActivity.getAdditionalMetrics())
                .duration(savedActivity.getDuration())
                .caloriesBurned(savedActivity.getCaloriesBurned())
                .startTime(savedActivity.getStartTime())
                .createdAt(savedActivity.getCreatedAt())
                .updatedAt(savedActivity.getUpdatedAt()).build();
        return response;
    }

    public List<ActivityResponse> getAllActivities(String userId) {
        List<Activity> activityList = activityRepositiory.findByUserId(userId);
//        List<ActivityResponse> response = new ArrayList<>();
//        for(Activity activity : activityList) response.add(mapToActivityResponse(activity));
//        return response;
        return activityList.stream().map(activity -> mapToActivityResponse(activity)).toList();
    }
}
