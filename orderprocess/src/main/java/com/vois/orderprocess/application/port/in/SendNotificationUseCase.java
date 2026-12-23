package com.vois.orderprocess.application.port.in;

public interface SendNotificationUseCase {
    void sendSuccess(long orderId);
    void sendCancellation(long orderId);
}
