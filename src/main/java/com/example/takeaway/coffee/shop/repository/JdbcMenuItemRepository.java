package com.example.takeaway.coffee.shop.repository;

import com.example.takeaway.coffee.shop.model.MenuItem;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcMenuItemRepository implements MenuItemRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<MenuItem> rowMapper =
            new BeanPropertyRowMapper<>(MenuItem.class);

    public JdbcMenuItemRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<MenuItem> findAll() {
        String sql = "SELECT * FROM menu_items ORDER BY id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<MenuItem> findById(Long id) {
        String sql = "SELECT * FROM menu_items WHERE id = ?";
        List<MenuItem> items = jdbcTemplate.query(sql, rowMapper, id);
        return items.stream().findFirst();
    }

    @Override
    public List<MenuItem> findAvailable() {
        String sql = "SELECT * FROM menu_items WHERE available = TRUE ORDER BY id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public List<MenuItem> findByCategory(String category) {
        String sql = "SELECT * FROM menu_items WHERE category = ? ORDER BY name";
        return jdbcTemplate.query(sql, rowMapper, category);
    }

    @Override
    public MenuItem save(MenuItem menuItem) {
        String sql = """
            INSERT INTO menu_items (name, description, price, category, available)
            VALUES (?, ?, ?, ?, ?)
            """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(
                    sql, new String[]{"id"});

            statement.setString(1, menuItem.getName());
            statement.setString(2, menuItem.getDescription());
            statement.setBigDecimal(3, menuItem.getPrice());
            statement.setString(4, menuItem.getCategory());
            statement.setBoolean(5, menuItem.isAvailable());

            return statement;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            menuItem.setId(keyHolder.getKey().longValue());
        }

        return menuItem;
    }

    @Override
    public boolean update(MenuItem menuItem) {
        String sql = """
            UPDATE menu_items
            SET name = ?, description = ?, price = ?, category = ?, available = ?
            WHERE id = ?
            """;

        int rowsUpdated = jdbcTemplate.update(
                sql,
                menuItem.getName(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.getCategory(),
                menuItem.isAvailable(),
                menuItem.getId()
        );

        return rowsUpdated > 0;
    }

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM menu_items WHERE id = ?";
        return jdbcTemplate.update(sql, id) > 0;
    }
}