package com.vois.orderprocess.adapter.in.camunda;

import com.github.javafaker.Faker;
import com.vois.orderprocess.application.port.in.PublishPaymentEventUseCase;
import com.vois.orderprocess.domain.model.PaymentEvent;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("paymentSuccessDelegate")
@Slf4j
public class PaymentSuccessDelegate implements JavaDelegate {
    private final PublishPaymentEventUseCase publishPaymentEventUseCase;
    private final Faker faker;

    public PaymentSuccessDelegate(PublishPaymentEventUseCase publishPaymentEventUseCase) {
        this.publishPaymentEventUseCase = publishPaymentEventUseCase;
        this.faker = new Faker();
    }

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        // Implementation for executing the delegate
        long orderId = (Long) execution.getVariable("orderId");
        String processInstanceId = execution.getProcessInstanceId();
        boolean paymentSuccessful = (Boolean) execution.getVariable("paymentStatus");
        double amount = (Double) execution.getVariable("amount");
        long eventId=Long.parseLong(faker.number().digits(10));
        String eventType = paymentSuccessful ? "PAYMENT_SUCCESSFUL" : "PAYMENT_FAILED";
        String timestamp = java.time.Instant.now().toString();
        PaymentEvent paymentEvent = new PaymentEvent(
                eventId,
                orderId,
                Long.parseLong(processInstanceId),
                amount,
                paymentSuccessful ? "SUCCESS" : "FAILED",
                eventType,
                timestamp
        );
        publishPaymentEventUseCase.publishPaymentEvent(paymentEvent)
                .thenAccept(result -> log.info("Payment event published successfully: {}", paymentEvent))
                .exceptionally(ex -> {
                    log.error("Failed to publish payment event: {}", paymentEvent, ex);
                    return null;
                });




    }
}
