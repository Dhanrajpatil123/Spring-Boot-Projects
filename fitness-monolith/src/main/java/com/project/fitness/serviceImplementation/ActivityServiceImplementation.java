package com.project.fitness.serviceImplementation;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import com.project.fitness.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityServiceImplementation implements ActivityService {

    private final ActivityRepository activityRepository;

    private final UserRepository userRepository;


    @Override
    public ActivityResponse trackActivity(ActivityRequest activity) {

        User user = this.userRepository.findById(activity.getUserId())
                .orElseThrow(() -> new RuntimeException("Invalid user: " + activity.getUserId()));

        Activity activity1 = Activity.builder()
                .user(user)
                .type(activity.getActivityType())
                .duration(activity.getDuration())
                .caloriesBurned(activity.getCaloriesBurned())
                .startTime(activity.getStartTime())
                .additionalMetrix(activity.getAdditionalMatrix())
                .build();

        Activity savedActivity = this.activityRepository.save(activity1);

        return mapToResponse(savedActivity);
    }



    @Override
    public List<ActivityResponse> getUserActivities(Integer userId) {

        User user = this.userRepository.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        List<Activity> activityList = this.activityRepository.findByUserId(userId);

        return activityList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }



    private ActivityResponse mapToResponse(Activity request) {

        return ActivityResponse.builder()
                .activityId(request.getId())
                .userId(request.getUser().getId())
                .activityType(request.getType())
                .additionalMatrix(request.getAdditionalMetrix())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .createdAt(request.getCreatedAt())
                .updatedAt(request.getUpdatedAt())
                .build();
    }
}
