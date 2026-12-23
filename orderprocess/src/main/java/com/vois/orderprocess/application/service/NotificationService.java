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
    public void sendSuccess(long orderId,String processInstanceId) {
        notificationPort.sendSuccess(new Notification(orderId, "Transaction Success",processInstanceId));
    }

    @Override
    public void sendCancellation(long orderId,String processInstanceId) {
        notificationPort.sendCancellation(new Notification(orderId, "Transaction Cancelled",processInstanceId));
    }
}
