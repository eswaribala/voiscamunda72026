package com.vois.simprocess.controllers;

import com.github.javafaker.Faker;
import com.vois.simprocess.dtos.SIMRequest;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/sim-activation")
public class SimActivationController {

    private final RuntimeService runtimeService;
    private Faker faker;

    public SimActivationController(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
        this.faker = new Faker();
    }

    @PostMapping("/v1.0")
    public Map<String,Object> activateSim(@RequestBody SIMRequest request) {
        Map<String,Object> variables = new HashMap<>();
        String requestId = "SIM_"+ UUID.randomUUID().toString();
        variables.put("customerId", request.adharNumber());
        variables.put("customerName", request.customerName());
        variables.put("simNumber", faker.number().digits(10));
        variables.put("activationPlan", request.activationPlan());
        variables.put("mobileNo", request.mobileNo());
        variables.put("kycVerified", request.kycVerified());

        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("Process_SIM_Activation", requestId, variables);
        Map<String,Object> response = new HashMap<>();
        response.put("requestId", requestId);
        response.put("businessKey", "requestId");
        response.put("processInstanceId", processInstance.getProcessInstanceId());
        response.put("message", "SIM Activation process started successfully");
        return response;
    }

}
