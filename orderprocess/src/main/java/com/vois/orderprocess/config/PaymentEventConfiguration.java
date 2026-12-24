package com.vois.orderprocess.config;

import com.vois.orderprocess.application.port.in.PublishPaymentEventUseCase;
import com.vois.orderprocess.application.port.out.PaymentEventPublisherPort;
import com.vois.orderprocess.application.service.PaymentEventService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentEventConfiguration {

    @Bean
    public PublishPaymentEventUseCase publishPaymentEventUseCase(
            PaymentEventPublisherPort publisher) {

        return new PaymentEventService(publisher);
    }
}
