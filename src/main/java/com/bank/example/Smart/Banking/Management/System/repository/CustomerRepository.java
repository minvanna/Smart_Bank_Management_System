package com.bank.example.Smart.Banking.Management.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.example.Smart.Banking.Management.System.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
