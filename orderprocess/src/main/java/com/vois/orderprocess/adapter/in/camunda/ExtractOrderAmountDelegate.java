package com.vois.orderprocess.adapter.in.camunda;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("extractOrderAmountDelegate")
@Slf4j
public class ExtractOrderAmountDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {

        double price = ((Number) execution.getVariable("price")).doubleValue();
        int quantity = ((Number) execution.getVariable("quantity")).intValue();
        double orderAmount = price * quantity;
        execution.setVariable("orderAmount", orderAmount);
        log.info("Extracted Order Amount: {}", orderAmount);

    }
}
