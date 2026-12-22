package com.vois.orderprocess.application.service;

import com.vois.orderprocess.application.port.in.StartOrderUseCase;
import com.vois.orderprocess.application.port.out.WorkFlowPort;

public class StartOrderService implements StartOrderUseCase {

    private final WorkFlowPort workFlowPort;
    public StartOrderService(WorkFlowPort workFlowPort) {
        this.workFlowPort = workFlowPort;
    }
    @Override
    public String startOrderProcess() {
        return workFlowPort.startOrderProcess();
    }
}
