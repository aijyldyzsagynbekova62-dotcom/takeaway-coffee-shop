package com.example.takeaway.coffee.shop.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.Objects;

public class CafeOrder {

    private Long id;

    @NotNull(message = "Customer is required")
    private Long customerId;

    private LocalDateTime createdAt;

    @NotBlank(message = "Order status is required")
    private String status = "NEW";

    public CafeOrder() {
    }

    public CafeOrder(Long id, Long customerId,
                     LocalDateTime createdAt, String status) {
        this.id = id;
        this.customerId = customerId;
        this.createdAt = createdAt;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CafeOrder{id=" + id
                + ", customerId=" + customerId
                + ", createdAt=" + createdAt
                + ", status='" + status + '\'' + '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof CafeOrder cafeOrder)) {
            return false;
        }
        return id != null && id.equals(cafeOrder.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
