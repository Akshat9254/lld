package org.design.questions.foodordering.approach1.restaurant;

public class Restaurant {
    private String name;
    private String city;
    private Menu menu;

    public Restaurant(String name, String city, Menu menu) {
        this.name = name;
        this.city = city;
        this.menu = menu;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
