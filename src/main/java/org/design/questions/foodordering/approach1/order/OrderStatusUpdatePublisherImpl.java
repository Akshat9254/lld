package org.design.questions.foodordering.approach1.order;

import java.util.ArrayList;
import java.util.List;

public class OrderStatusUpdatePublisherImpl implements OrderStatusUpdaterPublisher {
    private final List<OrderStatusUpdateConsumer> consumers = new ArrayList<>();

    @Override
    public void publish(OrderStatusUpdateEvent orderStatusUpdateEvent) {
        consumers.forEach(consumer -> consumer.onEvent(orderStatusUpdateEvent));
    }

    @Override
    public void addConsumer(OrderStatusUpdateConsumer orderStatusUpdateConsumer) {
        consumers.add(orderStatusUpdateConsumer);
    }
}
