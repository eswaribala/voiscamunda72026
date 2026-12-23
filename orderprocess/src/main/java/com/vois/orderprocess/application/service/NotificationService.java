package com.vois.orderprocess.application.service;

import com.vois.orderprocess.application.port.in.SendNotificationUseCase;
import com.vois.orderprocess.application.port.out.NotificationPort;
import com.vois.orderprocess.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service("notificationService")
@RequiredArgsConstructor
public class NotificationService implements SendNotificationUseCase {

    private final NotificationPort notificationPort;
    

    @Override
    public void sendSuccess(long orderId) {
        notificationPort.sendSuccess(new Notification(orderId, "Transaction Success"));
    }

    @Override
    public void sendCancellation(long orderId) {
        notificationPort.sendCancellation(new Notification(orderId, "Transaction Cancelled"));
    }
}
