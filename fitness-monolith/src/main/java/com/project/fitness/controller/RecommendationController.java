package com.project.fitness.controller;

import com.project.fitness.Models.Recommendation;
import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(@RequestBody RecommendationRequest request) {
        Recommendation recommendation = recommendationService.generateRecommendation(request);
        return ResponseEntity.status(HttpStatus.OK).body(recommendation);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getAllUserRecommendation(@PathVariable String UserId) {
        List<Recommendation> allRecommendations = recommendationService.getAllUserRecommendation(UserId);
        return ResponseEntity.status(HttpStatus.OK).body(allRecommendations);
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getAllActivityRecommendation(@PathVariable String activityId) {
        List<Recommendation> allRecommendations = recommendationService.getAllActivityRecommendation(activityId);
        return ResponseEntity.status(HttpStatus.OK).body(allRecommendations);
    }
}
