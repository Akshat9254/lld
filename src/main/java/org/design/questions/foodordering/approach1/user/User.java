package org.design.questions.foodordering.approach1.user;

import org.design.questions.foodordering.approach1.order.Order;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private Cart cart;
    private List<Order> orders = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                '}';
    }
}
