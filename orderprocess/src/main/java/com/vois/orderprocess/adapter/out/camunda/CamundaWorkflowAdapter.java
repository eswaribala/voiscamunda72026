package com.vois.orderprocess.adapter.out.camunda;

import com.vois.orderprocess.application.port.out.WorkFlowPort;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Component;

@Component
public class CamundaWorkflowAdapter implements WorkFlowPort {

   private final RuntimeService runtimeService;
    public CamundaWorkflowAdapter(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }
    @Override
    public String startOrderProcess() {
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("Process_Order");
        return processInstance.getProcessInstanceId();
    }
}
