package org.design.questions.foodordering.approach1.restaurant;

import java.util.List;

public class Menu {
    private final String id;
    private final List<MenuItem> menuItems;

    public Menu(String id, List<MenuItem> menuItems) {
        this.id = id;
        this.menuItems = menuItems;
    }

    public String getId() {
        return id;
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    @Override
    public String toString() {
        return "Menu{" +
                "id='" + id + '\'' +
                ", menuItems=" + menuItems +
                '}';
    }
}
