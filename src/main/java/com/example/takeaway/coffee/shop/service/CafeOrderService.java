package com.example.takeaway.coffee.shop.service;

import com.example.takeaway.coffee.shop.exception.InvalidDataException;
import com.example.takeaway.coffee.shop.exception.ResourceNotFoundException;
import com.example.takeaway.coffee.shop.model.CafeOrder;
import com.example.takeaway.coffee.shop.model.Customer;
import com.example.takeaway.coffee.shop.model.MenuItem;
import com.example.takeaway.coffee.shop.model.OrderItem;
import com.example.takeaway.coffee.shop.repository.CafeOrderRepository;
import com.example.takeaway.coffee.shop.repository.CustomerRepository;
import com.example.takeaway.coffee.shop.repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class CafeOrderService {

    private final CafeOrderRepository cafeOrderRepository;
    private final CustomerRepository customerRepository;
    private final MenuItemRepository menuItemRepository;

    private final Set<String> allowedStatuses =
            Set.of("NEW", "PREPARING", "READY", "COMPLETED", "CANCELLED");

    public CafeOrderService(
            CafeOrderRepository cafeOrderRepository,
            CustomerRepository customerRepository,
            MenuItemRepository menuItemRepository) {
        this.cafeOrderRepository = cafeOrderRepository;
        this.customerRepository = customerRepository;
        this.menuItemRepository = menuItemRepository;
    }

    @Transactional
    public CafeOrder placeOrder(
            String customerName,
            String phone,
            Long menuItemId,
            int quantity) {

        if (customerName == null || customerName.isBlank()) {
            throw new InvalidDataException("Customer name cannot be empty.");
        }
        if (phone == null || phone.isBlank()) {
            throw new InvalidDataException("Phone cannot be empty.");
        }
        if (menuItemId == null || menuItemId <= 0) {
            throw new InvalidDataException("Choose a menu item.");
        }
        if (quantity < 1) {
            throw new InvalidDataException("Quantity must be at least 1.");
        }

        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Menu item with ID " + menuItemId + " was not found."));

        if (!menuItem.isAvailable()) {
            throw new InvalidDataException("This menu item is unavailable.");
        }

        Customer customer = new Customer();
        customer.setName(customerName.trim());
        customer.setPhone(phone.trim());
        customer = customerRepository.save(customer);

        CafeOrder cafeOrder = new CafeOrder();
        cafeOrder.setCustomerId(customer.getId());
        cafeOrder.setStatus("NEW");
        cafeOrder = cafeOrderRepository.saveOrder(cafeOrder);

        OrderItem orderItem = new OrderItem();
        orderItem.setOrderId(cafeOrder.getId());
        orderItem.setMenuItemId(menuItem.getId());
        orderItem.setQuantity(quantity);
        orderItem.setUnitPrice(menuItem.getPrice());
        cafeOrderRepository.saveOrderItem(orderItem);

        return cafeOrder;
    }

    public List<CafeOrder> getAllOrders() {
        return cafeOrderRepository.findAllOrders();
    }

    public void updateStatus(Long orderId, String status) {
        if (orderId == null || orderId <= 0) {
            throw new InvalidDataException("Order ID must be positive.");
        }
        if (status == null || !allowedStatuses.contains(status.toUpperCase())) {
            throw new InvalidDataException("Choose a valid order status.");
        }

        boolean updated = cafeOrderRepository.updateStatus(
                orderId,
                status.toUpperCase()
        );

        if (!updated) {
            throw new ResourceNotFoundException(
                    "Order with ID " + orderId + " was not found.");
        }
    }
}