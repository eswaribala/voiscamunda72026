package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("reminderDelegate")
@Slf4j
public class ReminderDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {

        Integer reminderCount = (Integer) execution.getVariable("reminderCount");
        if (reminderCount == null) {
            reminderCount = 0;
        }
        reminderCount++;
        execution.setVariable("reminderCount", reminderCount);
        String customerName = (String) execution.getVariable("customerName");
        log.info("Sending reminder {} to customer {}", reminderCount, customerName);
    }
}
