package com.project.Fitness.DTO;

import com.project.Fitness.Model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequest {
    private String userID;
    private ActivityType type;
    private Map<String ,Object> additionalMetrics;
    private Integer duration;
    private Integer calorieburned;
    private LocalDateTime starttime;

}
