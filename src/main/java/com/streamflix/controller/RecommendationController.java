package com.streamflix.controller;

import com.streamflix.model.Movie;
import com.streamflix.service.RecommendationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/recommend/{userId}")
    public List<Movie> recommend(@PathVariable Long userId) {
        return recommendationService.getRecommendations(userId);
    }
}
