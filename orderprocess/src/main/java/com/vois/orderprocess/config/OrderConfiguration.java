package com.vois.orderprocess.config;

import com.vois.orderprocess.application.port.in.CancelOrderUseCase;
import com.vois.orderprocess.application.port.in.SaveOrderUseCase;
import com.vois.orderprocess.application.port.in.StartOrderUseCase;
import com.vois.orderprocess.application.port.out.OrderRepositoryPort;
import com.vois.orderprocess.application.port.out.WorkFlowPort;
import com.vois.orderprocess.application.service.OrderService;
import com.vois.orderprocess.application.service.StartOrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfiguration {
    @Bean
    public SaveOrderUseCase saveOrderUseCase(OrderRepositoryPort orderRepositoryPort) {
      return new OrderService(orderRepositoryPort);
    }

    @Bean
    public CancelOrderUseCase cancelOrderUseCase(OrderRepositoryPort orderRepositoryPort) {
        return new OrderService(orderRepositoryPort);
    }

    @Bean
    public StartOrderUseCase startOrderUseCase(WorkFlowPort workFlowPort) {
        return new StartOrderService(workFlowPort);
    }
}
