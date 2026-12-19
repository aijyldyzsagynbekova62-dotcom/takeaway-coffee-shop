package com.example.takeaway.coffee.shop.repository;

import com.example.takeaway.coffee.shop.model.CafeOrder;
import com.example.takeaway.coffee.shop.model.OrderItem;

import java.util.List;

public interface CafeOrderRepository {

    CafeOrder saveOrder(CafeOrder cafeOrder);

    OrderItem saveOrderItem(OrderItem orderItem);

    List<CafeOrder> findAllOrders();

    boolean updateStatus(Long orderId, String status);
}
