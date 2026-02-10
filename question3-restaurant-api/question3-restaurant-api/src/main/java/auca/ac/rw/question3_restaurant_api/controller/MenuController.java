package auca.ac.rw.question3_restaurant_api.controller;

import auca.ac.rw.question3_restaurant_api.model.MenuItem;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    
    private List<MenuItem> menuItems = new ArrayList<>();
    private Long nextId = 1L;

    public MenuController() {
        menuItems.add(new MenuItem(nextId++, "Margherita Pizza", "Main Course", 12.99, true));
        menuItems.add(new MenuItem(nextId++, "Caesar Salad", "Appetizer", 8.50, true));
        menuItems.add(new MenuItem(nextId++, "Tiramisu", "Dessert", 6.99, true));
    }

    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menuItems;
    }

    // ✅ ADD THIS METHOD - Get menu items by category
    @GetMapping("/category/{category}")
    public List<MenuItem> getMenuItemsByCategory(@PathVariable String category) {
        return menuItems.stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @GetMapping("/{id}")
    public MenuItem getMenuItemById(@PathVariable Long id) {
        return menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public MenuItem createMenuItem(@RequestBody MenuItem menuItem) {
        menuItem.setId(nextId++);
        menuItems.add(menuItem);
        return menuItem;
    }

    @PutMapping("/{id}")
    public MenuItem updateMenuItem(@PathVariable Long id, @RequestBody MenuItem updatedItem) {
        for (int i = 0; i < menuItems.size(); i++) {
            if (menuItems.get(i).getId().equals(id)) {
                updatedItem.setId(id);
                menuItems.set(i, updatedItem);
                return updatedItem;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteMenuItem(@PathVariable Long id) {
        menuItems.removeIf(item -> item.getId().equals(id));
        return "Menu item deleted successfully";
    }
}