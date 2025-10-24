package org.design.questions.foodordering.approach1.order;

public record OrderStatusUpdateEvent(
        Order order,
        OrderStatus oldStatus,
        OrderStatus newStatus
) {
}
