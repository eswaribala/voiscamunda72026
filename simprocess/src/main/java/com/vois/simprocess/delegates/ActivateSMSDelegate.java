package com.vois.simprocess.delegates;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("activateSMSDelegate")
@Slf4j
public class ActivateSMSDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        execution.setVariable("smsPack",true);
        log.info("SMS Plan Added....");
    }
}
