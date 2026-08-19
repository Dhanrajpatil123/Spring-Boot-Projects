package com.project.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecommendationRequest{

    private Integer userId;

    private Integer activityId;

    private List<String> improvements;

    private List<String> suggestion;

    private List<String> safety;
}
