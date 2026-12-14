package org.example.userauthservice_oct2026morning.clients;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducerClient {

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    public void putMessageInKafka(String topicName, String message) {
        //port, host
        kafkaTemplate.send(topicName, message);
    }
}
