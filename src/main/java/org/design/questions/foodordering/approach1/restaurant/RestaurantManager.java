package org.design.questions.foodordering.approach1.restaurant;

import org.design.questions.foodordering.approach1.common.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RestaurantManager {
    private static RestaurantManager instance;
    private RestaurantManager() {}
    public static RestaurantManager getInstance() {
        if(instance == null) {
            instance = new RestaurantManager();
        }

        return instance;
    }

    private final Map<String, Restaurant> restaurants = new HashMap<>();
    private final Map<String, List<Restaurant>> cityRestaurantsIndex = new HashMap<>();

    public void save(Restaurant restaurant) {
        restaurants.put(restaurant.getName(), restaurant);
        cityRestaurantsIndex.computeIfAbsent(restaurant.getCity(), k -> new ArrayList<>())
                .add(restaurant);
    }

    public List<Restaurant> findByCity(String city) {
        return cityRestaurantsIndex.getOrDefault(city, new ArrayList<>());
    }

    public Menu findMenuByName(String name) {
        if(!restaurants.containsKey(name)) {
            throw new ResourceNotFoundException("Restaurant not found with name: " + name);
        }

        return restaurants.get(name).getMenu();
    }
}
