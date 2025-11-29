package com.etiya.salesservice.transport.kafka.producer.order;

import com.etiya.common.events.CreateOrderEvent;
import com.etiya.common.events.CreateProductEvent;
import com.etiya.salesservice.transport.kafka.producer.product.CreateProductProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

@Service
public class CreateOrderProducer {

    //private final KafkaTemplate<String, CreateAddressEvent> kafkaTemplate;
    private final StreamBridge streamBridge;

    private static final Logger LOGGER = LoggerFactory.getLogger(CreateOrderProducer.class);

    public CreateOrderProducer(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }


    public void produceOrderCreated(CreateOrderEvent event) {
        streamBridge.send("orderCreated-out-0", event);
        LOGGER.info(String.format("Order created event => %s", event.orderId()));
        //Message<CreateAddressEvent> message = MessageBuilder.withPayload(event).setHeader(KafkaHeaders.TOPIC,"create-address").build();
        //kafkaTemplate.send(message);
    }
}
