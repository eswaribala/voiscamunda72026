package com.vois.orderprocess.adapter.in.camunda;

import com.vois.orderprocess.application.port.in.DeductPaymentUseCase;
import com.vois.orderprocess.domain.model.Payment;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("paymentGatewayDelegate")
@Slf4j
public class PaymentGatewayDelegate implements JavaDelegate {

    private final DeductPaymentUseCase deductPaymentUseCase;
    public PaymentGatewayDelegate(DeductPaymentUseCase deductPaymentUseCase) {
        this.deductPaymentUseCase = deductPaymentUseCase;
    }
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        long orderId=execution.getVariable("orderId")!=null?((Number)execution.getVariable("orderId")).longValue():0;
        Double amount=(Double) execution.getVariable("netAmount");
        Payment payment=deductPaymentUseCase.deductPayment(orderId,amount);
        execution.setVariable("paymentId",payment.paymentId());
        execution.setVariable("paymentStatus",payment.status());
        execution.setVariable("amount",payment.amount());
        log.info("Payment Deducted for Order Id {} with Payment Id {} and Status {}",orderId,payment.paymentId(),payment.status());


    }
}