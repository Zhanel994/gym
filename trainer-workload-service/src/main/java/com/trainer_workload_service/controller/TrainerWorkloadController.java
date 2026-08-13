package com.trainer_workload_service.controller;

import com.trainer_workload_service.dto.request.TrainerWorkloadRequest;
import com.trainer_workload_service.dto.response.TrainerWorkloadResponse;
import com.trainer_workload_service.service.TrainerWorkloadService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//REST Controller for trainer workload
@RestController
@RequestMapping("api/v1/workload")
public class TrainerWorkloadController {
    private final TrainerWorkloadService trainerWorkloadService;

    public TrainerWorkloadController(TrainerWorkloadService trainerWorkloadService) {
        this.trainerWorkloadService = trainerWorkloadService;
    }

    @PostMapping
    public ResponseEntity<String> updateWorkload(@Valid @RequestBody TrainerWorkloadRequest request) {
        trainerWorkloadService.updateWorkload(request);

        return ResponseEntity.ok("Trainer workload updated!");
    }

    @GetMapping
    public ResponseEntity<TrainerWorkloadResponse> getWorkload(@RequestParam String username, @RequestParam int year,
                                                               @RequestParam int month) {
        return ResponseEntity.ok(
                trainerWorkloadService.getWorkload(username, year, month)
        );
    }

    @DeleteMapping
    public ResponseEntity<String> deleteWorkload(@RequestParam String username) {
        trainerWorkloadService.deleteWorkload(username);

        return ResponseEntity.ok("Trainer workload deleted!");
    }
}
