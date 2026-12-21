package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("kycRejectionDelegate")
@Slf4j
public class KycRejectionDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String customerId = (String) execution.
                getVariable("customerId");
        log.info("KYC Rejection for customer: {}", customerId);
        execution.setVariable("kycStatus", "REJECTED");

    }
}
