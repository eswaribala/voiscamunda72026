package com.vois.orderprocess.adapter.out.kafka;

import com.vois.orderprocess.application.port.out.PaymentEventPublisherPort;
import com.vois.orderprocess.domain.model.PaymentEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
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
    public void publishPaymentEvent(PaymentEvent event) {
      try{
            kafkaTemplate.send(topicName, String.valueOf(event.orderId()), event)
                    .get(10, TimeUnit.SECONDS);

            log.info("Payment event published successfully: {}", event);
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Failed to publish payment event", e);
      } catch (TimeoutException e) {
          throw new RuntimeException(e);
      }


    }
}
