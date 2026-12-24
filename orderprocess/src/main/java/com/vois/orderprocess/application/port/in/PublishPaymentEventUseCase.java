package com.vois.orderprocess.application.port.in;

import com.vois.orderprocess.domain.model.PaymentEvent;

public interface PublishPaymentEventUseCase {
    void publishPaymentEvent(PaymentEvent event);
}
