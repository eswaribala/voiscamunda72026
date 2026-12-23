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
        Number orderAmount = (Number) execution.getVariable("orderAmount");
        Number discount = (Number) execution.getVariable("discount");
        double netAmount = orderAmount.doubleValue() - (orderAmount.doubleValue() * discount.doubleValue() / 100);
        execution.setVariable("netAmount", netAmount);
        log.info("Calculated Net Amount: {}", netAmount);
    }
}
