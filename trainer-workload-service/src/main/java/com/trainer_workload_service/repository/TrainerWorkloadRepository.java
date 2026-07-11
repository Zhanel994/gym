package com.trainer_workload_service.repository;

import com.trainer_workload_service.model.TrainerWorkload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TrainerWorkloadRepository extends JpaRepository<TrainerWorkload, Long> {
    Optional<TrainerWorkload> findByTrainerUsernameAndYearAndMonth(
            String trainerUsername,
            int year,
            int month
    );
}
