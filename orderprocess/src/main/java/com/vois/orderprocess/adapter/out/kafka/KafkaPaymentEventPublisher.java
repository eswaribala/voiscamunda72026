package com.vois.orderprocess.adapter.out.kafka;

import com.vois.orderprocess.application.port.out.PaymentEventPublisherPort;
import com.vois.orderprocess.domain.model.PaymentEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Component
@Slf4j
public class KafkaPaymentEventPublisher implements PaymentEventPublisherPort {
    @Value("${app.kafka.topic.payment-successful}")
    private String topicName;

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public KafkaPaymentEventPublisher(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    @Override
    public CompletableFuture<SendResult<String, PaymentEvent>> publishPaymentEvent(PaymentEvent event) {
           return  kafkaTemplate.send(topicName, String.valueOf(event.orderId()), event);
    }
}
