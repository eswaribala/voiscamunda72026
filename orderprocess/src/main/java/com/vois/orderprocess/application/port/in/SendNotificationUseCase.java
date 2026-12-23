package com.vois.orderprocess.application.port.in;

public interface SendNotificationUseCase {
    void sendSuccess(long orderId,String processInstanceId);
    void sendCancellation(long orderId,String processInstanceId);
}
