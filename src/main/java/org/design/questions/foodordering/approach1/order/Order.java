package org.design.questions.foodordering.approach1.order;

import org.design.questions.foodordering.approach1.payment.Payment;
import org.design.questions.foodordering.approach1.user.Cart;
import org.design.questions.foodordering.approach1.user.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String id;
    private final List<OrderItem> orderItems = new ArrayList<>();
    private final User user;
    private OrderStatus status;
    private Payment payment;
    private BigDecimal totalPrice = BigDecimal.ZERO;

    public Order(String id, User user) {
        this.id = id;
        this.user = user;
        this.status = OrderStatus.CREATED;
    }

    public static Order fromCart(Cart cart) {
        return new Order(
                "Ord1",
                cart.getUser()
        );
    }

    public void completePayment(Payment payment) {
        this.payment = payment;
        boolean paymentDone = payment.doPayment();
        if(paymentDone) {
            setStatus(OrderStatus.PROCESSED);
        } else {
            setStatus(OrderStatus.CANCELLED);
        }
    }

    public String getId() {
        return id;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public User getUser() {
        return user;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void addOrderItem(OrderItem orderItem) {
        orderItems.add(orderItem);
        totalPrice = totalPrice.add(orderItem.getPrice());
    }

    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", user=" + user +
                ", status=" + status +
                ", orderItems=" + orderItems +
                ", payment=" + payment +
                '}';
    }
}
