package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("escalatedResponseTimeout")
@Slf4j
public class EscalatedResponseTimeout implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        execution.setVariable("status","Escalated");
        execution.setVariable("activationCompleted",false);
        log.warn("Network Activation Response Timeout");
        log.info("Process Instance Id {}",execution.getProcessInstanceId());

    }
}
