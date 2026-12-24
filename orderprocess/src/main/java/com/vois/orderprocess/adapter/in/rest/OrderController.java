package com.vois.orderprocess.adapter.in.rest;

import com.vois.orderprocess.application.port.in.StartOrderUseCase;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/order")
@SecurityRequirement(name = "bearerAuth")
public class OrderController {

    private final StartOrderUseCase startOrderUseCase;

    public OrderController(StartOrderUseCase startOrderUseCase) {
        this.startOrderUseCase = startOrderUseCase;
    }

    @PostMapping("/start")
    @PreAuthorize("hasRole('ORDER_EXECUTIVE')")
    public Map<String, String> startOrderProcess() {

        String processInstanceId =
                startOrderUseCase.startOrderProcess();

        return Map.of(
                "processInstanceId", processInstanceId,
                "status", "started"
        );
    }
}
