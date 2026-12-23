package com.vois.orderprocess.adapter.in.camunda;

import com.vois.orderprocess.application.port.in.RefundPaymentUseCase;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("refundPaymentDelegate")
@Slf4j
public class RefundPaymentDelegate implements JavaDelegate {

    private final RefundPaymentUseCase refundPaymentUseCase;
    public RefundPaymentDelegate(RefundPaymentUseCase refundPaymentUseCase) {
        this.refundPaymentUseCase = refundPaymentUseCase;
    }

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        log.info("Refunding Payment");
        long paymentId =((Number)execution.getVariable("paymentId")).longValue();
        execution.setVariable("paymentId",paymentId);
        refundPaymentUseCase.refundPayment(paymentId);
        execution.setVariable("status","Payment Refunded");
        execution.setVariable("refundAmount",execution.getVariable("amount"));
        log.info("Payment Refunded Successfully with Payment Id {}",paymentId);
    }
}
