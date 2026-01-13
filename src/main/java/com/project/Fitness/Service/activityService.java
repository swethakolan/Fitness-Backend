package com.project.Fitness.Service;

import com.project.Fitness.DTO.ActivityRequest;
import com.project.Fitness.DTO.ActivityResponse;
import com.project.Fitness.Model.Activity;
import com.project.Fitness.Model.User;
import com.project.Fitness.Repository.ActivityRepository;
import com.project.Fitness.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class activityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;


    public ActivityResponse trackActivity(ActivityRequest request) {
        User user=userRepository.findById(request.getUserID()).
                orElseThrow(() -> new RuntimeException("invalid user"));

        Activity activity=Activity.builder()
                .user(user)
                .type(request.getType())
                .additionalMetrics(request.getAdditionalMetrics())
                .duration(request.getDuration())
                .calorieburned(request.getCalorieburned())
                .starttime(request.getStarttime())
                .build();
        Activity savedActivity = activityRepository.saveAndFlush(activity);
        return ActivityResponse.builder()
                .id(savedActivity.getId())
                .userID(savedActivity.getUser().getId())
                .type(savedActivity.getType())
                .additionalMetrics(savedActivity.getAdditionalMetrics())
                .duration(savedActivity.getDuration())
                .calorieburned(savedActivity.getCalorieburned())
                .starttime(savedActivity.getStarttime())
                .createdAt(savedActivity.getCreatedAt())
                .updatedAt(savedActivity.getUpdatedAt())
                .build();

    }


    public @Nullable List<ActivityResponse> getActivityUser(String userID) {
        List<Activity> activityList=activityRepository.findByUserId(userID);
        List<ActivityResponse> responseList=activityList.stream().map(activity -> ActivityResponse.builder()
                .id(activity.getId())
                .userID(activity.getUser().getId())
                .type(activity.getType())
                .additionalMetrics(activity.getAdditionalMetrics())
                .duration(activity.getDuration())
                .calorieburned(activity.getCalorieburned())
                .starttime(activity.getStarttime())
                .createdAt(activity.getCreatedAt())
                .updatedAt(activity.getUpdatedAt())
                .build())
                .toList();
        return responseList;
    }
}






//List<ActivityResponse> responseList = activityList.stream()
//        .map(activity -> ActivityResponse.builder()
//                .id(activity.getId())
//                .userID(activity.getUser().getId())
//                .type(activity.getType())
//                .additionalMetrics(activity.getAdditionalMetrics())
//                .duration(activity.getDuration())
//                .calorieburned(activity.getCalorieburned())
//                .starttime(activity.getStarttime())
//                .createdAt(activity.getCreatedAt())
//                .updatedAt(activity.getUpdatedAt())
//                .build())
//        .toList();
//
//        return responseList;