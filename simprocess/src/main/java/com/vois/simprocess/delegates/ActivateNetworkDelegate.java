package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("activateNetworkDelegate")
@Slf4j
public class ActivateNetworkDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Object mobileNumber = execution.getVariable("mobileNo");
        execution.setVariable("networkActivated", true);
        log.info("Activating network for mobile number: {}", mobileNumber);
    }
}
