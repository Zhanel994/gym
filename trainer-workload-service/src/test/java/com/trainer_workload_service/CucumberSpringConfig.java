package com.trainer_workload_service;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

//configuration class for cucumber and spring integration
@CucumberContextConfiguration
@SpringBootTest(classes = TrainerWorkloadServiceApplication.class)
public class CucumberSpringConfig {

}
