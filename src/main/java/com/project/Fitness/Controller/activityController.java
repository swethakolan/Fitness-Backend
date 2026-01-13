package com.project.Fitness.Controller;

import com.project.Fitness.DTO.ActivityRequest;
import com.project.Fitness.DTO.ActivityResponse;
import com.project.Fitness.Service.activityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class activityController {
    private final activityService activityService;
    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(activityService.trackActivity(request));
    }
    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getActivityUser(@RequestHeader(value = "x-user-id") String userID)
    {
        return ResponseEntity.ok(activityService.getActivityUser(userID));
    }
}
