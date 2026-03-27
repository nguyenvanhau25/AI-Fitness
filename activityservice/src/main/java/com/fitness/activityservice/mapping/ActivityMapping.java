package com.fitness.activityservice.mapping;


import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.model.Activity;

public class ActivityMapping {
    // chuyển từ activity sang activity response
    public static ActivityResponse convertToResponse(Activity activity){
        ActivityResponse activityResponse = new ActivityResponse();
        activityResponse.setId(activity.getId());
        activityResponse.setUserId(activity.getUserId());
        activityResponse.setDuration(activity.getDuration());
        activityResponse.setType(activity.getType());
        activityResponse.setCalo(activity.getCalo());
        activityResponse.setStartTime(activity.getStartTime());
        activityResponse.setCreateAt(activity.getCreateAt());
        activityResponse.setAdditionalMetrics(activity.getAdditionalMetrics());
        activityResponse.setUpdateAt(activity.getUpdateAt());
        return activityResponse;
    }
}
