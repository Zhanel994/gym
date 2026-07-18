package com.trainer_workload_service.jms;

import com.trainer_workload_service.dto.request.TrainerWorkloadRequest;
import com.trainer_workload_service.service.TrainerWorkloadService;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class TrainerWorkloadConsumer {
    private final TrainerWorkloadService trainerWorkloadService;

    public TrainerWorkloadConsumer(
            TrainerWorkloadService trainerWorkloadService
    ) {
        this.trainerWorkloadService = trainerWorkloadService;
    }

    @JmsListener(destination = "trainer.workload.queue")
    public void receive(TrainerWorkloadRequest request) {

        trainerWorkloadService.updateWorkload(request);

    }
}
