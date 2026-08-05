package com.trainer_workload_service.steps;

import com.trainer_workload_service.dto.request.TrainerWorkloadRequest;
import com.trainer_workload_service.model.TrainerWorkload;
import com.trainer_workload_service.model.TrainingMonth;
import com.trainer_workload_service.model.TrainingYear;
import com.trainer_workload_service.repository.TrainerWorkloadRepository;
import com.trainer_workload_service.service.TrainerWorkloadService;
import io.cucumber.java.en.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

//cucumber step definition class
public class WorkloadSteps {
    @Autowired
    private TrainerWorkloadService service;

    @Autowired
    private TrainerWorkloadRepository repository;

    //matches given step for an empty workload
    @Given("trainer {string} has no workload")
    public void trainerHasNoWorkload(String username){
        repository.deleteByTrainerUsername(username); //removes all workload for the trainer
    }

    //matches given step for an existing workload
    @Given("trainer {string} has workload {int}")
    public void trainerHasWorkload(String username, Integer duration) {
        //removes existing workload for the trainer
        repository.deleteAll(
                repository.findAll()
                        .stream()
                        .filter(w -> w.getTrainerUsername().equals(username))
                        .toList()
        );

        TrainerWorkload workload = new TrainerWorkload(); //creates a new workload object
        workload.setTrainerUsername(username);

        TrainingMonth month = new TrainingMonth();
        month.setMonth(LocalDate.now().getMonthValue());
        month.setTrainingSummaryDuration(duration);

        TrainingYear year = new TrainingYear();
        year.setYear(LocalDate.now().getYear());
        year.getMonths().add(month);

        workload.getYears().add(year);

        repository.save(workload); //saves the workload
    }

    //matches the delete message step
    @When("delete workload message is received with duration {int}")
    public void deleteWorkloadMessageIsReceivedWithDuration(Integer duration) {
        TrainerWorkloadRequest request = new TrainerWorkloadRequest();

        request.setTrainerUsername("Michael.Jordan");
        request.setTrainingDuration(duration);
        request.setTrainingDate(LocalDate.now());
        request.setActionType("DELETE");

        service.updateWorkload(request);
    }

    //matches the add message step
    @When("training workload message is received with duration {int}")
    public void receiveTraining(Integer duration){
        TrainerWorkloadRequest request = new TrainerWorkloadRequest();

        request.setTrainerUsername("Michael.Jordan");
        request.setTrainerFirstName("Michael");
        request.setTrainerLastName("Jordan");
        request.setTrainingDuration(duration);
        request.setTrainingDate(LocalDate.now());
        request.setActionType("ADD");
        request.setActive(true);

        service.updateWorkload(request);
    }

    //matches the verification step
    @Then("trainer workload should be {int}")
    public void workloadShouldBe(Integer expected){
        TrainerWorkload workload = repository.findByTrainerUsername("Michael.Jordan").orElseThrow();

        //reads the stored workload duration
        int actual = workload.getYears()
                .get(0)
                .getMonths()
                .get(0)
                .getTrainingSummaryDuration();

        assertEquals(expected, actual);
    }
}