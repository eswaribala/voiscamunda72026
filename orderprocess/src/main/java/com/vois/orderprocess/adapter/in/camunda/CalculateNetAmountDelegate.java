package com.vois.orderprocess.adapter.in.camunda;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("calculateNetAmountDelegate")
@Slf4j
public class CalculateNetAmountDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Double orderAmount = (Double) execution.getVariable("orderAmount");
        Double discount = (Double) execution.getVariable("discount");
        Double netAmount = orderAmount - (orderAmount * discount / 100);
        execution.setVariable("netAmount", netAmount);
        log.info("Calculated Net Amount: {}", netAmount);
    }
}
