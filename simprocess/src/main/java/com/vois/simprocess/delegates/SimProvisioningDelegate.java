package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("simProvisioningDelegate")
@Slf4j
public class SimProvisioningDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
         Object simNumber = execution.getVariable("simNumber");
         execution.setVariable("SimProvisioning", true);
         execution.setVariable("status", "SIM_PROVISIONED");
            log.info("SIM Provisioned with SIM Number {}", simNumber);

    }
}
