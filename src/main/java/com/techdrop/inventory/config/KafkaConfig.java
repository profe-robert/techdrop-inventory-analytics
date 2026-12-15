package com.techdrop.inventory.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${app.kafka.sales-topic}")
    private String salesTopic;

    // =========================================================================
    // TODO [OBJETIVO 4A - Estudiante]:
    // Definir un @Bean de tipo NewTopic usando TopicBuilder.name(salesTopic)
    // con 3 particiones (.partitions(3)) y 1 réplica (.replicas(1)) para que
    // las ventas se distribuyan por productId como Key.
    // =========================================================================

}