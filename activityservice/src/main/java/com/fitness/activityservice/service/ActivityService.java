package com.fitness.activityservice.service;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.mapping.ActivityMapping;
import com.fitness.activityservice.model.Activity;
import com.fitness.activityservice.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository repo;
    private final UserValidationService userValidationService;

    public ActivityResponse trackActivity(ActivityRequest activityRequest) {

        boolean isValidUser = userValidationService.validateUser(activityRequest.getUserId());
        if (!isValidUser) {
            throw new RuntimeException("Invalid user");
        }
        Activity activity = Activity.builder()
                .userId(activityRequest.getUserId())
                .type(activityRequest.getActivityType())
                .duration(activityRequest.getDuration())
                .calo(activityRequest.getCalo())
                .startTime(activityRequest.getStartTime())
                .additionalMetrics(activityRequest.getAdditionalMectrics())
                .build();

        Activity response = repo.save(activity);
        ActivityResponse rp = ActivityMapping.convertToResponse(response);
        return rp;
    }

    public List<ActivityResponse> getActivity(String userId) {
        List <Activity> activities = repo.findByUserId(userId);
        return activities
                .stream()
                .map(ActivityMapping::convertToResponse).collect(Collectors.toList());
    }
}
