package com.trainer_workload_service.model;

import java.util.ArrayList;
import java.util.List;

public class TrainingYear {
    private int year;
    private List<TrainingMonth> months = new ArrayList<>();

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<TrainingMonth> getMonths() {
        return months;
    }

    public void setMonths(List<TrainingMonth> months) {
        this.months = months;
    }
}
