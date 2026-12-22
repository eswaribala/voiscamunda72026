package com.vois.orderprocess.adapter.in.camunda;

import com.vois.orderprocess.application.port.in.SaveOrderUseCase;
import com.vois.orderprocess.domain.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("saveOrderDelegate")
@Slf4j
public class SaveOrderDelegate implements JavaDelegate {
    private final SaveOrderUseCase saveOrderUseCase;
    public SaveOrderDelegate(SaveOrderUseCase saveOrderUseCase) {
        this.saveOrderUseCase = saveOrderUseCase;
    }
    @Override
    public void execute(DelegateExecution execution) throws Exception {

        log.info("Saving Order");
        long orderId =((Number)execution.getVariable("orderId")).longValue();
        String customerId = (String) execution.getVariable("customerId");
        String customerName = (String) execution.getVariable("customerName");
        String productId = (String) execution.getVariable("productId");
        String productName = (String) execution.getVariable("productName");
        double price = ((Number) execution.getVariable("price")).doubleValue();
        int quantity = ((Number) execution.getVariable("quantity")).intValue();

        Order order=new Order(orderId,customerId,customerName,productId,productName,price,quantity);
         Order savedOrder= saveOrderUseCase.saveOrder(order);
         execution.setVariable("orderId",savedOrder.orderId());
         execution.setVariable("status","Order Saved");
         log.info("Order Saved Successfully with Order Id {}",savedOrder.orderId());
    }
}
