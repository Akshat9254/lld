package org.design.questions.foodordering.approach1;

import org.design.questions.foodordering.approach1.notification.EmailNotificationSender;
import org.design.questions.foodordering.approach1.notification.NotificationService;
import org.design.questions.foodordering.approach1.order.Order;
import org.design.questions.foodordering.approach1.order.OrderManager;
import org.design.questions.foodordering.approach1.order.OrderStatus;
import org.design.questions.foodordering.approach1.order.OrderStatusUpdatePublisherImpl;
import org.design.questions.foodordering.approach1.payment.Payment;
import org.design.questions.foodordering.approach1.payment.UpiPaymentStrategy;
import org.design.questions.foodordering.approach1.restaurant.Menu;
import org.design.questions.foodordering.approach1.restaurant.MenuItem;
import org.design.questions.foodordering.approach1.restaurant.Restaurant;
import org.design.questions.foodordering.approach1.restaurant.RestaurantManager;
import org.design.questions.foodordering.approach1.user.Cart;
import org.design.questions.foodordering.approach1.user.CartItem;
import org.design.questions.foodordering.approach1.user.User;

import java.math.BigDecimal;
import java.util.List;

public class FoodOrderingApplication {

    public static final String SEPARATOR = "===============================================================";

    public static void main(String[] args) {
        User user = new User("John Doe");
        Cart cart = new Cart("C1");
        user.setCart(cart);
        cart.setUser(user);

        RestaurantManager restaurantManager = getRestaurantManager();
        OrderManager orderManager = OrderManager.getInstance();

        List<Restaurant> bangaloreRestaurants = restaurantManager.findByCity("Bangalore");
        System.out.println("Listing all Restaurants in Bangalore");
        bangaloreRestaurants.forEach(System.out::println);

        System.out.println(SEPARATOR);

        Restaurant selectedRestaurant = bangaloreRestaurants.getFirst();
        System.out.println("Selected Restaurant: " + selectedRestaurant);

        System.out.println(SEPARATOR);

        System.out.println("Listing menu for " + selectedRestaurant.getName());
        Menu menu = selectedRestaurant.getMenu();
        System.out.println(menu);

        System.out.println(SEPARATOR);
        System.out.println("Adding 1 Panner Butter Masala and 4 Rotis");
        cart.addCartItem(new CartItem(menu.getMenuItems().getFirst(), 1));
        cart.addCartItem(new CartItem(menu.getMenuItems().get(2), 4));
        System.out.println("Total Cart Price: " + cart.getTotalPrice()); // 1 * 250 + 4 * 25 = 350

        System.out.println(SEPARATOR);
        Order order = orderManager.createOrder(cart);
        user.addOrder(order);
        System.out.println("Created order: " + order);

        System.out.println(SEPARATOR);
        System.out.println("Completing payment for order: " + order.getId());
        order.completePayment(new Payment("P1", order.getTotalPrice(), order, new UpiPaymentStrategy("r1@bank")));
        System.out.println("Order Status: " + order.getStatus());

        System.out.println(SEPARATOR);

        OrderStatusUpdatePublisherImpl orderStatusUpdaterPublisher = new OrderStatusUpdatePublisherImpl();
        orderManager.setOrderStatusUpdaterPublisher(orderStatusUpdaterPublisher);
        NotificationService notificationService = new NotificationService();
        orderStatusUpdaterPublisher.addConsumer(notificationService);
        notificationService.setNotificationSender(new EmailNotificationSender("r1@example.com"));

        System.out.println("Updating Status to Out for Delivery");
        orderManager.updateOrderStatus(order.getId(), OrderStatus.OUT_FOR_DELIVERY);
    }

    private static RestaurantManager getRestaurantManager() {
        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        Restaurant restaurant1 = new Restaurant("R1", "Bangalore", new Menu("M1", List.of(
                new MenuItem("Paneer Butter Masala", BigDecimal.valueOf(250)),
                new MenuItem("Kadai Panner", BigDecimal.valueOf(220)),
                new MenuItem("Roti", BigDecimal.valueOf(25)),
                new MenuItem("Soup", BigDecimal.valueOf(150))

        )));

        Restaurant restaurant2 = new Restaurant("R2", "Bangalore", new Menu("M2", List.of(
                new MenuItem("Plain Dosa", BigDecimal.valueOf(70)),
                new MenuItem("Idli", BigDecimal.valueOf(120)),
                new MenuItem("Masala Dosa", BigDecimal.valueOf(120)),
                new MenuItem("Uttapam", BigDecimal.valueOf(80))

        )));

        Restaurant restaurant3 = new Restaurant("R3", "Pune", new Menu("M3", List.of(
                new MenuItem("Vada Pav", BigDecimal.valueOf(40)),
                new MenuItem("Missal Pav", BigDecimal.valueOf(60)),
                new MenuItem("Panner Kolhapur", BigDecimal.valueOf(220)),
                new MenuItem("Roti", BigDecimal.valueOf(20))

        )));

        restaurantManager.save(restaurant1);
        restaurantManager.save(restaurant2);
        restaurantManager.save(restaurant3);
        return restaurantManager;
    }
}
