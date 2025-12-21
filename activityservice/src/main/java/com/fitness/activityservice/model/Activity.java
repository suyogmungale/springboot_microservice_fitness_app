package com.fitness.activityservice.model;

import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Map;
import java.time.LocalDateTime;

@Document("activities")
public class Activity {
    private String id;
    private String userId;
    private ActivityTpe type;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private Map<String, Object> additionalMatrics;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
