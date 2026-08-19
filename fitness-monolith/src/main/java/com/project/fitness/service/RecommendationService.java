package com.project.fitness.service;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Recommendation;

import java.util.List;

public interface RecommendationService {

    Recommendation generateRecommendation(RecommendationRequest request);

    List<Recommendation> recommendationByUserId(Integer userId);

    List<Recommendation> recommendationByActivityId(Integer activityId);

}
