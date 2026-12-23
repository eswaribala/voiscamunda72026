package com.vois.orderprocess.application.port.out;

import com.vois.orderprocess.domain.model.Payment;

public interface PaymentGatewayPort {

    Payment deductPayment(long orderId, double amount);
    Payment refundPayment(long paymentId);
}
