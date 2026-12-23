package com.vois.orderprocess.adapter.out.messaging;

import com.vois.orderprocess.application.port.out.NotificationPort;
import com.vois.orderprocess.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class CamundaMessageAdapter implements NotificationPort {
    private final RuntimeService runtimeService;
    @Override
    public void sendSuccess(Notification notification) {

        log.info("Sending Success Notification for Order Id {} and Process Instance Id {}",notification.orderId(),notification.processInstanceId());
        log.info("Successful Message: {}",notification.message());
    }

    @Override
    public void sendCancellation(Notification notification) {
        log.info("Sending Cancellation Notification for Order Id {} and Process Instance Id {}",notification.orderId(),notification.processInstanceId());
        log.info("Cancellation Message: {}",notification.message());
    }
}
