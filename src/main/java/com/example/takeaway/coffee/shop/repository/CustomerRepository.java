package com.example.takeaway.coffee.shop.repository;

import com.example.takeaway.coffee.shop.model.Customer;

public interface CustomerRepository {

    Customer save(Customer customer);
}