package com.vois.orderprocess.application.port.out;

import com.vois.orderprocess.domain.model.PaymentEvent;

public interface PaymentEventPublisherPort {
    void publishPaymentEvent(PaymentEvent event);
}
