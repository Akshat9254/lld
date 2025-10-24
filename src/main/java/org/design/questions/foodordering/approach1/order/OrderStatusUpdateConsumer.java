package org.design.questions.foodordering.approach1.order;

public interface OrderStatusUpdateConsumer {
    void onEvent(OrderStatusUpdateEvent orderStatusUpdateEvent);
}
