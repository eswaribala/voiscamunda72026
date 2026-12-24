package com.vois.orderprocess.application.service;

import com.vois.orderprocess.application.port.in.PublishPaymentEventUseCase;
import com.vois.orderprocess.application.port.out.PaymentEventPublisherPort;
import com.vois.orderprocess.domain.model.PaymentEvent;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

public class PaymentEventService implements PublishPaymentEventUseCase {

    private final PaymentEventPublisherPort publisher;

    public PaymentEventService(PaymentEventPublisherPort publisher) {
        this.publisher = publisher;
    }

    @Override
    public CompletableFuture<SendResult<String, PaymentEvent>> publishPaymentEvent(PaymentEvent event) {
        return publisher.publishPaymentEvent(event);
    }
}
