package com.vois.orderprocess.adapter.in.rest;

import com.vois.orderprocess.application.port.in.StartOrderUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final StartOrderUseCase startOrderUseCase;
    public OrderController(StartOrderUseCase startOrderUseCase) {
        this.startOrderUseCase = startOrderUseCase;
    }

    @PostMapping("/start")
    public String startOrderProcess() {
        String processInstanceId = startOrderUseCase.startOrderProcess();
        return Map.of("processInstanceId", processInstanceId,"status","started").toString();
    }
}
