package com.trainer_workload_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

//entity for trainer workload
@Document(collection = "trainer_workloads")
@CompoundIndex(name = "trainer_name_index", def = "{'trainerFirstName' : 1, 'trainerLastName' : 1}")
public class TrainerWorkload {
    @Id
    private String id;

    private String trainerUsername;
    private String trainerFirstName;
    private String trainerLastName;
    private boolean active;
    private List<TrainingYear> years = new ArrayList<>();

    public String getId() {
        return id;
    }

    public String getTrainerUsername() {
        return trainerUsername;
    }

    public void setTrainerUsername(String trainerUsername) {
        this.trainerUsername = trainerUsername;
    }

    public String getTrainerFirstName() {
        return trainerFirstName;
    }

    public void setTrainerFirstName(String trainerFirstName) {
        this.trainerFirstName = trainerFirstName;
    }

    public String getTrainerLastName() {
        return trainerLastName;
    }

    public void setTrainerLastName(String trainerLastName) {
        this.trainerLastName = trainerLastName;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<TrainingYear> getYears() {
        return years;
    }

    public void setYears(List<TrainingYear> years) {
        this.years = years;
    }
}
