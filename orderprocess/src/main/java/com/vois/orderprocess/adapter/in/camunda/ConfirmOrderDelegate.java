package com.vois.orderprocess.adapter.in.camunda;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("confirmOrderDelegate")
@Slf4j
public class ConfirmOrderDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {

        double price = ((Number) execution.getVariable("price")).doubleValue();
        if (price < 1000000) {
            execution.setVariable("orderStatus", true);
            log.info("Order Confirmed Successfully for Order Id {}", execution.getVariable("orderId"));
        } else {
            execution.setVariable("orderStatus", false);
            log.info("Order Rejected for Order Id {}", execution.getVariable("orderId"));
        }

    }
}
