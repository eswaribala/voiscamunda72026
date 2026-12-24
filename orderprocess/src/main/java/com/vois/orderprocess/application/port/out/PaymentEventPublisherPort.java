package com.vois.orderprocess.application.port.out;

import com.vois.orderprocess.domain.model.PaymentEvent;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

public interface PaymentEventPublisherPort {
    CompletableFuture<SendResult<String, PaymentEvent>> publishPaymentEvent(PaymentEvent event);
}
