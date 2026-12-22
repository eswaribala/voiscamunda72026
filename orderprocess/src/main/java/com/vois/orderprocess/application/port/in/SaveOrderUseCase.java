package com.vois.orderprocess.application.port.in;

import com.vois.orderprocess.domain.model.Order;

public interface SaveOrderUseCase {
    Order saveOrder(Order order);
}
