package com.vois.orderprocess.adapter.out.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    //create new topic for payment event
    @Value("${app.kafka.topic.payment-successful}")
    private String paymentSuccessTopic;

    public NewTopic createKafkaTopic() {
        return TopicBuilder
                .name(paymentSuccessTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }

}
