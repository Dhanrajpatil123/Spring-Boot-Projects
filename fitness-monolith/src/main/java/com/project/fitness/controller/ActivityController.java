package com.project.fitness.controller;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.service.ActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/activities")
public class ActivityController {


    public final ActivityService activityService;


    @PostMapping
    public ResponseEntity<?> tractActivity(@Valid @RequestBody ActivityRequest activityRequest){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.activityService.trackActivity(activityRequest));
    }


    @GetMapping
    public ResponseEntity<?> getAllActivities(@RequestHeader(value = "X-User-ID") Integer userId){

        List<ActivityResponse> responseList = this.activityService.getUserActivities(userId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(responseList);
    }

}
