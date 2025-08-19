package com.ciget.kafkademo.services;

import com.ciget.kafkademo.events.ProductCreatedEvent;
import com.ciget.kafkademo.models.CreateProductModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ProductServiceImpl implements ProductService {
    private Logger LOGGER = LoggerFactory.getLogger(ProductServiceImpl.class);

    KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate;

    public ProductServiceImpl(KafkaTemplate<String, ProductCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    @Override
    public String createProduct(CreateProductModel product) {
        String productId = UUID.randomUUID().toString();
        var productCreatedEvent = new ProductCreatedEvent(productId, product.getTitle(), product.getPrice(), product.getQuantity());

        CompletableFuture<SendResult<String, ProductCreatedEvent>> future = kafkaTemplate.send("product-created-event-topic", productId, productCreatedEvent);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                LOGGER.error("Error sending message to Kafka"+ ex.getMessage());
            } else {
                LOGGER.info("Message sent to Kafka");
            }
        });

        return productId;
    }
}
