package com.example.takeaway.coffee.shop.repository;

import com.example.takeaway.coffee.shop.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class JdbcCustomerRepository implements CustomerRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcCustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Customer save(Customer customer) {
        String sql = "INSERT INTO customers (name, phone) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(
                    sql, new String[]{"id"});

            statement.setString(1, customer.getName());
            statement.setString(2, customer.getPhone());

            return statement;
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            customer.setId(keyHolder.getKey().longValue());
        }

        return customer;
    }
}
