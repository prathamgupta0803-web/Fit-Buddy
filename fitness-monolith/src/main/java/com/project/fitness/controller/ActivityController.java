package com.project.fitness.controller;

import com.project.fitness.Models.Activity;
import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/activities")
public class ActivityController {
    private final ActivityService activityService;

    @PostMapping("/track")
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request) {
        ActivityResponse response = activityService.trackActivity(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("get/all/activities")
    public ResponseEntity<List<ActivityResponse>> getAllActivities(
            @RequestHeader(value = "User-Id") String userId) {
        List<ActivityResponse> activities = activityService.getAllActivities(userId);
        return ResponseEntity.status(HttpStatus.OK).body(activities);
    }
}
