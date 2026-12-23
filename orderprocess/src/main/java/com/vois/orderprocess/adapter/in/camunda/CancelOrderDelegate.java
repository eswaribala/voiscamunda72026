package com.vois.orderprocess.adapter.in.camunda;

import com.vois.orderprocess.application.port.in.CancelOrderUseCase;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("cancelOrderDelegate")
@Slf4j
public class CancelOrderDelegate implements JavaDelegate {

    private final CancelOrderUseCase cancelOrderUseCase;

    public CancelOrderDelegate(CancelOrderUseCase cancelOrderUseCase) {
        this.cancelOrderUseCase = cancelOrderUseCase;
    }

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        long orderId = ((Number) execution.getVariable("orderId")).longValue();
        cancelOrderUseCase.cancelOrder(orderId);
        execution.setVariable("status", "Order Cancelled");
        log.info("Order Cancelled Successfully with Order Id {}", orderId);
    }
}
