package com.project.fitness.dto;

import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequest {

    private String email;

    private String password;

    private String firstName;

    private String lastName;

}
