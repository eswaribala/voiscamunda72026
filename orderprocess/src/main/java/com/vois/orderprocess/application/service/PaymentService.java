package com.vois.orderprocess.application.service;

import com.vois.orderprocess.application.port.in.DeductPaymentUseCase;
import com.vois.orderprocess.application.port.in.RefundPaymentUseCase;
import com.vois.orderprocess.application.port.out.PaymentGatewayPort;
import com.vois.orderprocess.domain.model.Payment;

public class PaymentService implements DeductPaymentUseCase, RefundPaymentUseCase {
    private final PaymentGatewayPort paymentGatewayPort;

    public PaymentService(PaymentGatewayPort paymentGatewayPort) {
        this.paymentGatewayPort = paymentGatewayPort;
    }

    @Override
    public Payment refundPayment(long paymentId) {
        return paymentGatewayPort.refundPayment(paymentId);
    }

    @Override
    public Payment deductPayment(long orderId, double amount) {
        return paymentGatewayPort.deductPayment(orderId, amount);
    }
}
