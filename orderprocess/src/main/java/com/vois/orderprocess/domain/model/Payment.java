package com.vois.orderprocess.domain.model;

public record Payment(long paymentId, long orderId, double amount, boolean status) {
}
