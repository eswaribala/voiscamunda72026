package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("cancelSimDelegate")
@Slf4j
public class CancelSimDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        execution.setVariable("status", "SIM_CANCELLED");
        execution.setVariable("activationStatus", "CANCELLED");
        String customerId = (String) execution.getVariable("customerId");
        log.info("SIM cancelled for customer {}", customerId);
    }
}
