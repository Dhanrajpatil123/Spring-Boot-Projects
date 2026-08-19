package com.project.fitness.repository;

import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Integer> {


    List<Recommendation> findByUserId(Integer userId);

    List<Recommendation> findByActivityId(Integer activityId);
}
