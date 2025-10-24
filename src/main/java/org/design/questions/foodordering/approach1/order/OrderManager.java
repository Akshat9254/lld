package org.design.questions.foodordering.approach1.order;

import org.design.questions.foodordering.approach1.common.ResourceNotFoundException;
import org.design.questions.foodordering.approach1.user.Cart;

import java.util.HashMap;
import java.util.Map;

public class OrderManager {
    private static OrderManager instance;
    private OrderManager() {}

    public static OrderManager getInstance() {
        if(instance == null) {
            instance = new OrderManager();
        }

        return instance;
    }

    private final Map<String, Order> orders = new HashMap<>();
    private OrderStatusUpdaterPublisher orderStatusUpdaterPublisher;

    public OrderManager(OrderStatusUpdaterPublisher orderStatusUpdaterPublisher) {
        this.orderStatusUpdaterPublisher = orderStatusUpdaterPublisher;
    }

    public void setOrderStatusUpdaterPublisher(OrderStatusUpdaterPublisher orderStatusUpdaterPublisher) {
        this.orderStatusUpdaterPublisher = orderStatusUpdaterPublisher;
    }

    public Order createOrder(Cart cart) {
        Order order = Order.fromCart(cart);
        cart.getCartItems().stream()
                .map(OrderItem::fromCartItem)
                .forEach(order::addOrderItem);
        orders.put(order.getId(), order);
        return order;
    }

    public void updateOrderStatus(String orderId, OrderStatus newStatus) {
        if(!orders.containsKey(orderId)) {
            throw new ResourceNotFoundException("Order not found with id:" + orderId);
        }

        Order order = orders.get(orderId);
        OrderStatus oldStatus = order.getStatus();
        order.setStatus(newStatus);
        orderStatusUpdaterPublisher.publish(new OrderStatusUpdateEvent(order, oldStatus, newStatus));
    }
}
