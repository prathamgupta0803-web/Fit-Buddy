package com.project.fitness.service;

import com.project.fitness.Models.Activity;
import com.project.fitness.Models.Recommendation;
import com.project.fitness.Models.User;
import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;

    public Recommendation generateRecommendation(RecommendationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()-> new RuntimeException("User with UserId: "+request.getUserId()+" Does not exists"));

        Activity activity = activityRepository.findById(request.getActivityId())
                .orElseThrow(()-> new RuntimeException("Activity with ActivityId: "+request.getActivityId()+" Does not exists"));

        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .type(request.getType())
                .recommendation(request.getRecommendation())
                .improvements(request.getImprovements())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety()).build();
        return recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getAllUserRecommendation(String userId) {
        List<Recommendation> allRecommendations = recommendationRepository.findByUserId(userId);
        return allRecommendations;
    }

    public List<Recommendation> getAllActivityRecommendation(String activityId) {
        List<Recommendation> allRecommendations = recommendationRepository.findByActivityIdId(activityId);
        return allRecommendations;
    }
}
