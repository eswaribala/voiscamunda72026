package com.vois.orderprocess.application.service;

import com.vois.orderprocess.application.port.in.CancelOrderUseCase;
import com.vois.orderprocess.application.port.in.SaveOrderUseCase;
import com.vois.orderprocess.application.port.out.OrderRepositoryPort;
import com.vois.orderprocess.domain.model.Order;


public class OrderService implements SaveOrderUseCase, CancelOrderUseCase {
    private final OrderRepositoryPort orderRepositoryPort;

    public OrderService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order saveOrder(Order order) {
        return orderRepositoryPort.saveOrder(order);
    }

    @Override
    public void cancelOrder(long orderId) {
        orderRepositoryPort.cancelOrder(orderId);
    }
}
