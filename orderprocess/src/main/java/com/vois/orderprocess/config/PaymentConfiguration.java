package com.vois.orderprocess.config;

import com.vois.orderprocess.application.port.in.CancelOrderUseCase;
import com.vois.orderprocess.application.port.in.DeductPaymentUseCase;
import com.vois.orderprocess.application.port.in.RefundPaymentUseCase;
import com.vois.orderprocess.application.port.out.OrderRepositoryPort;
import com.vois.orderprocess.application.port.out.PaymentGatewayPort;
import com.vois.orderprocess.application.service.OrderService;
import com.vois.orderprocess.application.service.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfiguration {
    @Bean
    public DeductPaymentUseCase deductPaymentUseCase(PaymentGatewayPort paymentGatewayPort) {
        return new PaymentService(paymentGatewayPort);
    }

    @Bean
    public RefundPaymentUseCase refundPaymentUseCase(PaymentGatewayPort paymentGatewayPort) {
        return new PaymentService(paymentGatewayPort);
    }
}
