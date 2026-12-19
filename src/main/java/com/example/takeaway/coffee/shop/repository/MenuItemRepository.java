package com.example.takeaway.coffee.shop.repository;

import com.example.takeaway.coffee.shop.model.MenuItem;

import java.util.List;
import java.util.Optional;

public interface MenuItemRepository {

    List<MenuItem> findAll();

    Optional<MenuItem> findById(Long id);

    List<MenuItem> findAvailable();

    List<MenuItem> findByCategory(String category);

    MenuItem save(MenuItem menuItem);

    boolean update(MenuItem menuItem);

    boolean deleteById(Long id);
}
