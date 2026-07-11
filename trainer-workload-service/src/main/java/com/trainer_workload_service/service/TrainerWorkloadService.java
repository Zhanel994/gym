package com.trainer_workload_service.service;

import com.trainer_workload_service.dto.request.TrainerWorkloadRequest;
import com.trainer_workload_service.dto.response.TrainerWorkloadResponse;
import com.trainer_workload_service.model.TrainerWorkload;
import com.trainer_workload_service.repository.TrainerWorkloadRepository;
import org.springframework.stereotype.Service;

//trainer workload business logic
@Service
public class TrainerWorkloadService {
    private final TrainerWorkloadRepository repository;

    public TrainerWorkloadService(TrainerWorkloadRepository repository) {
        this.repository = repository;
    }

    //сreates or updates a trainer's monthly workload
    public void updateWorkload(TrainerWorkloadRequest request) {
        int year = request.getTrainingDate().getYear();
        int month = request.getTrainingDate().getMonthValue();

        TrainerWorkload workload =
                repository.findByTrainerUsernameAndYearAndMonth(
                                request.getTrainerUsername(),
                                year,
                                month
                        )
                        .orElseGet(() -> {

                            TrainerWorkload newWorkload = new TrainerWorkload();

                            newWorkload.setTrainerUsername(request.getTrainerUsername());
                            newWorkload.setTrainerFirstName(request.getTrainerFirstName());
                            newWorkload.setTrainerLastName(request.getTrainerLastName());
                            newWorkload.setActive(request.isActive());
                            newWorkload.setYear(year);
                            newWorkload.setMonth(month);
                            newWorkload.setTrainingSummaryDuration(0);

                            return newWorkload;
                        });

        if (request.getActionType().equalsIgnoreCase("ADD")) {
            workload.setTrainingSummaryDuration(workload.getTrainingSummaryDuration() + request.getTrainingDuration());
        } else if (request.getActionType().equalsIgnoreCase("DELETE")) {
            workload.setTrainingSummaryDuration(
                    Math.max(0, workload.getTrainingSummaryDuration() - request.getTrainingDuration())
            );
        }
        repository.save(workload);
    }

    //returns the trainer's workload for the specified month and year
    public TrainerWorkloadResponse getWorkload(String username, int year, int month) {

        TrainerWorkload workload = repository.findByTrainerUsernameAndYearAndMonth(username, year, month)
                                             .orElseThrow(() -> new RuntimeException("Trainer workload not found"));

        TrainerWorkloadResponse response = new TrainerWorkloadResponse();

        response.setTrainerUsername(workload.getTrainerUsername());
        response.setTrainerFirstName(workload.getTrainerFirstName());
        response.setTrainerLastName(workload.getTrainerLastName());
        response.setActive(workload.isActive());
        response.setYear(workload.getYear());
        response.setMonth(workload.getMonth());
        response.setTrainingSummaryDuration(workload.getTrainingSummaryDuration());

        return response;
    }
}
