package com.trainer_workload_service.service;

import com.trainer_workload_service.dto.request.TrainerWorkloadRequest;
import com.trainer_workload_service.dto.response.TrainerWorkloadResponse;
import com.trainer_workload_service.model.TrainerWorkload;
import com.trainer_workload_service.model.TrainingMonth;
import com.trainer_workload_service.model.TrainingYear;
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
        TrainerWorkload trainerWorkload = repository
                                                    .findByTrainerUsername(request.getTrainerUsername())
                                                    .orElseGet(() -> {
                                                        TrainerWorkload workload = new TrainerWorkload();

                                                        workload.setTrainerUsername(request.getTrainerUsername());
                                                        workload.setTrainerFirstName(request.getTrainerFirstName());
                                                        workload.setTrainerLastName(request.getTrainerLastName());
                                                        workload.setActive(request.isActive());

                                                        return workload;
                                                    });

        int yearValue = request.getTrainingDate().getYear();
        int monthValue = request.getTrainingDate().getMonthValue();

        TrainingYear year = trainerWorkload.getYears()
                                                    .stream()
                                                    .filter(y -> y.getYear() == yearValue)
                                                    .findFirst()
                                                    .orElseGet(() -> {
                                                        TrainingYear newYear = new TrainingYear();
                                                        newYear.setYear(yearValue);

                                                        trainerWorkload.getYears().add(newYear);

                                                        return newYear;
                                                    });

        TrainingMonth month = year.getMonths()
                                            .stream()
                                            .filter(m -> m.getMonth() == monthValue)
                                            .findFirst()
                                            .orElseGet(() -> {
                                                TrainingMonth newMonth = new TrainingMonth();
                                                newMonth.setMonth(monthValue);
                                                newMonth.setTrainingSummaryDuration(0);

                                                year.getMonths().add(newMonth);

                                                return newMonth;
                                            });

        if (request.getActionType().equalsIgnoreCase("ADD")) {
            month.setTrainingSummaryDuration(month.getTrainingSummaryDuration() + request.getTrainingDuration());
        } else {
            month.setTrainingSummaryDuration(Math.max(0, month.getTrainingSummaryDuration() - request.getTrainingDuration()));
        }

        repository.save(trainerWorkload);
    }

    //returns the trainer's workload for the specified month and year
    public TrainerWorkloadResponse getWorkload(String username, int year, int month) {
        TrainerWorkload trainer = repository.findByTrainerUsername(username)
                                                                            .orElseThrow(() ->
                                                                                    new RuntimeException("Trainer not found"));

        TrainingYear trainingYear = trainer.getYears()
                                                    .stream()
                                                    .filter(y -> y.getYear() == year)
                                                    .findFirst()
                                                    .orElseThrow(() ->
                                                            new RuntimeException("Year not found"));

        TrainingMonth trainingMonth = trainingYear.getMonths()
                                                            .stream()
                                                            .filter(m -> m.getMonth() == month)
                                                            .findFirst()
                                                            .orElseThrow(() ->
                                                                    new RuntimeException("Month not found"));

        TrainerWorkloadResponse response = new TrainerWorkloadResponse();

        response.setTrainerUsername(trainer.getTrainerUsername());
        response.setTrainerFirstName(trainer.getTrainerFirstName());
        response.setTrainerLastName(trainer.getTrainerLastName());
        response.setActive(trainer.isActive());
        response.setYear(trainingYear.getYear());
        response.setMonth(trainingMonth.getMonth());
        response.setTrainingSummaryDuration(trainingMonth.getTrainingSummaryDuration());

        return response;
    }

    public void deleteWorkload(String username) {
        repository.deleteByTrainerUsername(username);
    }
}
