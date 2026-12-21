package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("customerBillingDelegate")
@Slf4j
public class CustomerBillingDelegate implements JavaDelegate {
    @Override
    public void execute(org.camunda.bpm.engine.delegate.DelegateExecution execution) throws Exception {
        // Implementation for customer billing
        String customerId = (String) execution.getVariable("customerId");
        execution.setVariable("billingStatus", "BILLED");
        log.info("Customer Billing Started for{}",customerId);
    }
}
