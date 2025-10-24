package org.design.questions.foodordering.approach1.user;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private String id;
    private final List<CartItem> cartItems = new ArrayList<>();
    private User user;
    private BigDecimal totalPrice = BigDecimal.ZERO;

    public Cart(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void addCartItem(CartItem cartItem) {
        cartItems.add(cartItem);
        totalPrice = totalPrice.add(cartItem.getPrice());
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public String getId() {
        return id;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }
}
