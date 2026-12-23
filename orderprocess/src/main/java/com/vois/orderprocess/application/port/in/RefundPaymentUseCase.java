package com.vois.orderprocess.application.port.in;

import com.vois.orderprocess.domain.model.Payment;

public interface RefundPaymentUseCase {
    Payment refundPayment(long paymentId);
}
