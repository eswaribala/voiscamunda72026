package com.vois.simprocess.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component(value = "simRequestDelegate")
public class SimRequestDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {

        String requestId =
                execution.getProcessBusinessKey();
        String customerId =
                (String) execution.getVariable("customerId");

        execution.setVariable("status", "REQUEST_RECEIVED");
    }
}
