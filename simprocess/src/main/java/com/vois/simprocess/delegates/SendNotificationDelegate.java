package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("sendNotificationDelegate")
@Slf4j
public class SendNotificationDelegate implements JavaDelegate {
    @Override
    public void execute(org.camunda.bpm.engine.delegate.DelegateExecution execution) throws Exception {
        // Implementation for sending notification
        String customerName = (String) execution.getVariable("customerName");
        execution.setVariable("notificationSent", true);
        log.info("Dear Customer {}, your request has been processed and SIM card activated.", customerName);
    }
}
