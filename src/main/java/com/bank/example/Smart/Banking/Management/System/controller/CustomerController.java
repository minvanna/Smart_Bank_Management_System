package com.bank.example.Smart.Banking.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.example.Smart.Banking.Management.System.entity.Customer;
import com.bank.example.Smart.Banking.Management.System.service.CustomerService;

@RestController
@RequestMapping("/customercontroller")
public class CustomerController {
	@Autowired
	private CustomerService cuservice;
	@PostMapping("/createcustomer")
	public Customer create(@RequestBody Customer customer) {
		return cuservice.create(customer);
		
	}
	@GetMapping
	public List<Customer> getAll(){
		return cuservice.getAll();
		
	}
	@GetMapping("/{id}")
	public Customer getById(@PathVariable Long id) {
		return cuservice.getById(id);
		
	}
	@PutMapping("/{id}")
	public Customer update(@PathVariable Long id , @RequestBody Customer customer) {
		return cuservice.update(id, customer);
		
	}
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		cuservice.delete(id);
		return "Delete Success Now";
		
	}

}
