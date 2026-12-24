package com.vois.orderprocess.application.service;

import com.vois.orderprocess.application.port.in.PublishPaymentEventUseCase;
import com.vois.orderprocess.application.port.out.PaymentEventPublisherPort;
import com.vois.orderprocess.domain.model.PaymentEvent;

public class PaymentEventService implements PublishPaymentEventUseCase {

    private final PaymentEventPublisherPort publisher;

    public PaymentEventService(PaymentEventPublisherPort publisher) {
        this.publisher = publisher;
    }

    @Override
    public void publishPaymentEvent(PaymentEvent event) {
        publisher.publishPaymentEvent(event);
    }
}
