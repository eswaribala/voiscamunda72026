package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("activateDataDelegate")
@Slf4j
public class ActivateDataDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
       execution.setVariable("dataPlan",true);
       log.info("Customer added Data Plan....");
    }
}
