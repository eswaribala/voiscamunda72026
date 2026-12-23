package com.vois.orderprocess.application.port.in;

import com.vois.orderprocess.domain.model.Payment;

public interface DeductPaymentUseCase {
    Payment deductPayment(long orderId, double amount);
}
