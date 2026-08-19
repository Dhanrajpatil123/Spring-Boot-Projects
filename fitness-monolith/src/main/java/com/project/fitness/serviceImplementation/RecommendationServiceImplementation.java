package com.project.fitness.serviceImplementation;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;
import com.project.fitness.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationServiceImplementation implements RecommendationService {

    private final RecommendationRepository recommendationRepository;

    private final UserRepository userRepository;

    private final ActivityRepository activityRepository;

    @Override
    public Recommendation generateRecommendation(RecommendationRequest request) {

        User user = this.userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found : " + request.getUserId()));


        Activity activity = this.activityRepository.findById(request.getActivityId())
                .orElseThrow(() -> new RuntimeException("Activity not found : " + request.getActivityId()));


        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovements())
                .suggestion(request.getSuggestion())
                .safety(request.getSafety())
                .build();

        return this.recommendationRepository.save(recommendation);
    }

    @Override
    public List<Recommendation> recommendationByUserId(Integer userId) {

        return this.recommendationRepository.findByUserId(userId);
    }

    @Override
    public List<Recommendation> recommendationByActivityId(Integer activityId) {

        return this.recommendationRepository.findByActivityId(activityId);
    }


}
