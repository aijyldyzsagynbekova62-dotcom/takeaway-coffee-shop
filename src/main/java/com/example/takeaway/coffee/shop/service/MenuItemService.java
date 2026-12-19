package com.example.takeaway.coffee.shop.service;

import com.example.takeaway.coffee.shop.exception.InvalidDataException;
import com.example.takeaway.coffee.shop.exception.ResourceNotFoundException;
import com.example.takeaway.coffee.shop.model.MenuItem;
import com.example.takeaway.coffee.shop.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public List<MenuItem> getAvailableMenuItems() {
        return menuItemRepository.findAvailable();
    }

    public List<MenuItem> getMenuItemsByCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new InvalidDataException("Category cannot be empty.");
        }
        return menuItemRepository.findByCategory(category.trim());
    }

    public MenuItem getMenuItemById(Long id) {
        validateId(id);

        return menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Menu item with ID " + id + " was not found."));
    }

    public MenuItem addMenuItem(MenuItem menuItem) {
        validateMenuItem(menuItem);
        menuItem.setId(null);
        return menuItemRepository.save(menuItem);
    }

    public MenuItem updateMenuItem(Long id, MenuItem menuItem) {
        validateId(id);
        validateMenuItem(menuItem);

        if (menuItemRepository.findById(id).isEmpty()) {
            throw new ResourceNotFoundException(
                    "Menu item with ID " + id + " was not found.");
        }

        menuItem.setId(id);
        menuItemRepository.update(menuItem);
        return menuItem;
    }

    public void deleteMenuItem(Long id) {
        validateId(id);

        if (!menuItemRepository.deleteById(id)) {
            throw new ResourceNotFoundException(
                    "Menu item with ID " + id + " was not found.");
        }
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidDataException("ID must be a positive number.");
        }
    }

    private void validateMenuItem(MenuItem menuItem) {
        if (menuItem == null) {
            throw new InvalidDataException("Menu item cannot be empty.");
        }
        if (menuItem.getName() == null || menuItem.getName().isBlank()) {
            throw new InvalidDataException("Name cannot be empty.");
        }
        if (menuItem.getPrice() == null
                || menuItem.getPrice().signum() <= 0) {
            throw new InvalidDataException("Price must be greater than zero.");
        }
        if (menuItem.getCategory() == null
                || menuItem.getCategory().isBlank()) {
            throw new InvalidDataException("Category cannot be empty.");
        }
    }
}

