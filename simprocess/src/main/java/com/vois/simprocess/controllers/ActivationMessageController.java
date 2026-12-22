package com.vois.simprocess.controllers;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activation")
public class ActivationMessageController {
    private final RuntimeService runtimeService;

    public ActivationMessageController(RuntimeService runtimeService){
        this.runtimeService=runtimeService;
    }
    @PostMapping("/completed/{processInstanceId}")
    public String sendActivationMessage(@PathVariable String processInstanceId){
                  runtimeService.createMessageCorrelation("Message_Activation_Completed")
                          .processInstanceId(processInstanceId)
                          .setVariable("activationStatus","SUCCESS")
                          .correlate();

                  return "Activation Message Sent Successfully";
    }
}
