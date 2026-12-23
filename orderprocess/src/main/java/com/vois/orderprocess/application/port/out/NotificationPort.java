package com.vois.orderprocess.application.port.out;

import com.vois.orderprocess.domain.model.Notification;

public interface NotificationPort {
    void sendSuccess(Notification notification);
    void sendCancellation(Notification notification);
}
