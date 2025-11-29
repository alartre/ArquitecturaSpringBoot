package com.scalian.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Value;

// 2. Kafka Classes
import org.springframework.kafka.core.KafkaAdmin;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.config.TopicBuilder; // No se usa TopicBuilder en tu código, pero es bueno tenerlo
import org.apache.kafka.clients.admin.AdminClientConfig; // <-- SOLUCIÓN AdminClientConfig

// Clases de Java Utilities
import java.util.Map;
import java.util.HashMap; // <-- SOLUCIÓN HashMap

@Configuration
public class KafkaTopicConfig {

    @Value(value = "${spring.kafka.bootstrap-servers}")
    private String bootstrapAddress;

    @Bean
    public KafkaAdmin kafkaAdmin() {
        Map<String, Object> configs = new HashMap<>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapAddress);
        return new KafkaAdmin(configs);
    }

    @Bean
    public NewTopic topic1() {
        // Nota: Si usaras TopicBuilder, el código se vería así:
        // return TopicBuilder.name("baeldung").partitions(1).replicas(1).build();
        return new NewTopic("TopicDePrueba", 1, (short) 1);
    }
}