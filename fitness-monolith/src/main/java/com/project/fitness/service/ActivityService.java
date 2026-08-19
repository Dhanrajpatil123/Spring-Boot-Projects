package com.project.fitness.service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;

import java.util.List;

public interface ActivityService {

    ActivityResponse trackActivity(ActivityRequest activity);

    List<ActivityResponse> getUserActivities(Integer userId);
}
