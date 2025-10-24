package org.design.questions.foodordering.approach1.order;

public interface OrderStatusUpdaterPublisher {
    void publish(OrderStatusUpdateEvent orderStatusUpdateEvent);
    void addConsumer(OrderStatusUpdateConsumer orderStatusUpdateConsumer);
}
