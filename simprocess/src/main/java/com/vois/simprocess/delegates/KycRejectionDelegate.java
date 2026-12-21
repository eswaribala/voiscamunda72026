package com.vois.simprocess.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("kycRejectionDelegate")
public class KycRejectionDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String customerId = (String) execution.
                getVariable("customerId");
        System.out.println("KYC Rejection for customer: " + customerId);
        execution.setVariable("kycStatus", "REJECTED");

    }
}
