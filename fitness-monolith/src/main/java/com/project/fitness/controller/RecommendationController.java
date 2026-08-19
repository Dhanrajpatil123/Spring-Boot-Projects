package com.project.fitness.controller;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Recommendation;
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


    @PostMapping
    public ResponseEntity<?> generateRecommendation(@RequestBody RecommendationRequest request){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.recommendationService.generateRecommendation(request));
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getRecommendationByUserId(@PathVariable Integer userId){

        List<Recommendation> recommendationList = this.recommendationService.recommendationByUserId(userId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(recommendationList);
    }


    @GetMapping("/activity/{activityId}")
    public ResponseEntity<?> getRecommendationByActivityId(@PathVariable Integer activityId){

        List<Recommendation> recommendationList = this.recommendationService.recommendationByActivityId(activityId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(recommendationList);
    }


}
