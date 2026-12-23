package com.vois.orderprocess.application.port.out;

import com.vois.orderprocess.domain.model.Order;

public interface OrderRepositoryPort {
    Order saveOrder(Order order);
    void cancelOrder(long orderId);
}
