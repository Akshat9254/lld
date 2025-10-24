package org.design.questions.foodordering.approach1.order;

import org.design.questions.foodordering.approach1.restaurant.MenuItem;
import org.design.questions.foodordering.approach1.user.CartItem;

import java.math.BigDecimal;

public class OrderItem {
    private MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public static OrderItem fromCartItem(CartItem cartItem) {
        return new OrderItem(cartItem.getMenuItem(), cartItem.getQuantity());
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return menuItem.getPrice().multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "menuItem=" + menuItem +
                ", quantity=" + quantity +
                '}';
    }
}
