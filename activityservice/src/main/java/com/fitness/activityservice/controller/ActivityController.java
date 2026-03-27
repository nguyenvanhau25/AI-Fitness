package com.fitness.activityservice.controller;


import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.service.ActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
@Tag(name = "activitycontroller" , description = "api for activities")
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping("/track")
    @Operation(summary = "Record activity")
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request) {
        return ResponseEntity.ok(activityService.trackActivity(request));
    }

    @GetMapping
    @Operation(summary = "see activity")
    public ResponseEntity<List<ActivityResponse>> getActivity(@RequestHeader("UserID") String userId) {
        return ResponseEntity.ok(activityService.getActivity(userId));
    }
}
