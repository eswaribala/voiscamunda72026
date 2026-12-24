package com.vois.orderprocess.domain.model;

public record PaymentEvent(long eventId, long orderId,
                           long processInstanceId, double amount,
                           String paymentStatus, String eventType,
                           String timestamp) {
}
