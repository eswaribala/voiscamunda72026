package com.vois.orderprocess.adapter.out.messaging;

import com.vois.orderprocess.application.port.out.NotificationPort;
import com.vois.orderprocess.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class CamundaMessageAdapter implements NotificationPort {
    private final RuntimeService runtimeService;
    @Override
    public void sendSuccess(Notification notification) {
        runtimeService.createMessageCorrelation("Message_Transaction_Success")
                .processInstanceId(notification.processInstanceId())
                .setVariable("orderId", notification.orderId())
                .setVariable("message", notification.message())
                .correlate();



    }

    @Override
    public void sendCancellation(Notification notification) {
        runtimeService.createMessageCorrelation("Message_Order_Cancel")
                .processInstanceId(notification.processInstanceId())
                .setVariable("orderId", notification.orderId())
                .setVariable("message", notification.message())
                .correlate();
    }
}
