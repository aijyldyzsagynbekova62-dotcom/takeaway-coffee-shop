package com.example.takeaway.coffee.shop.repository;

import com.example.takeaway.coffee.shop.model.CafeOrder;
import com.example.takeaway.coffee.shop.model.OrderItem;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcCafeOrderRepository implements CafeOrderRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcCafeOrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public CafeOrder saveOrder(CafeOrder cafeOrder) {
        String sql = """
            INSERT INTO cafe_orders (customer_id, status)
            VALUES (?, ?)
            """;

        Long id = jdbcTemplate.queryForObject(
                sql + " RETURNING id",
                Long.class,
                cafeOrder.getCustomerId(),
                cafeOrder.getStatus()
        );

        cafeOrder.setId(id);
        return cafeOrder;
    }

    @Override
    public OrderItem saveOrderItem(OrderItem orderItem) {
        String sql = """
            INSERT INTO order_items (order_id, menu_item_id, quantity, unit_price)
            VALUES (?, ?, ?, ?)
            RETURNING id
            """;

        Long id = jdbcTemplate.queryForObject(
                sql,
                Long.class,
                orderItem.getOrderId(),
                orderItem.getMenuItemId(),
                orderItem.getQuantity(),
                orderItem.getUnitPrice()
        );

        orderItem.setId(id);
        return orderItem;
    }

    @Override
    public List<CafeOrder> findAllOrders() {
        String sql = "SELECT * FROM cafe_orders ORDER BY created_at DESC";

        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(CafeOrder.class)
        );
    }

    @Override
    public boolean updateStatus(Long orderId, String status) {
        String sql = "UPDATE cafe_orders SET status = ? WHERE id = ?";

        return jdbcTemplate.update(sql, status, orderId) > 0;
    }
}
