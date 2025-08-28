package com.fitness.aiservice.service;

import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    public final RecommendationRepository recommendationRepository;

    public List<Recommendation> getUserRecommendation(String userid) {
        return recommendationRepository.findUserById(userid);
    }

    public Recommendation getActivityRecommendation(String activityid) {
        return recommendationRepository.findByActivityId(activityid)
                .orElseThrow(()->new RuntimeException("No Recommendation For This Activity : "+activityid));
    }
}
