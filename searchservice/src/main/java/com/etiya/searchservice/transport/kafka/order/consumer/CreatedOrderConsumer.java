package com.etiya.searchservice.transport.kafka.order.consumer;

import com.etiya.common.events.CreateCustomerEvent;
import com.etiya.common.events.CreateOrderEvent;
import com.etiya.searchservice.domain.CustomerSearch;
import com.etiya.searchservice.domain.Order;
import com.etiya.searchservice.service.CustomerSearchService;
import com.etiya.searchservice.transport.kafka.customer.consumer.CreatedCustomerConsumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Configuration
public class CreatedOrderConsumer {
    private final CustomerSearchService customerSearchService;
    private final Logger LOGGER = LoggerFactory.getLogger(CreatedOrderConsumer.class);

    public CreatedOrderConsumer(CustomerSearchService customerSearchService) {
        this.customerSearchService = customerSearchService;
    }

    @Bean
    public Consumer<CreateOrderEvent> orderCreated(){
        return event -> {
            Order order = new Order(event.orderId(), event.billingAccountId());
            customerSearchService.addOrder(order);
            LOGGER.info(String.format("Consumed Order => %s", event.orderId()));
        };
    }
}
