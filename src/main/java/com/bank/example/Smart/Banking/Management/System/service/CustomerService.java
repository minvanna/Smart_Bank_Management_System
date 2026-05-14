package com.bank.example.Smart.Banking.Management.System.service;

import java.util.List;

import com.bank.example.Smart.Banking.Management.System.entity.Customer;

public interface CustomerService {
	Customer create(Customer customer);
	List<Customer> getAll();
	Customer getById(Long id);
	Customer update(Long id,Customer customer);
    void delete(Long id);

}
