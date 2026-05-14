package com.bank.example.Smart.Banking.Management.System.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.example.Smart.Banking.Management.System.entity.Customer;
import com.bank.example.Smart.Banking.Management.System.repository.CustomerRepository;
import com.bank.example.Smart.Banking.Management.System.service.CustomerService;
@Service
public class CustomerServiceImpl implements CustomerService{
	@Autowired
	private CustomerRepository Curepo;

	@Override
	public Customer create(Customer customer) {
		// TODO Auto-generated method stub
		return Curepo.save(customer);
	}

	@Override
	public List<Customer> getAll() {
		// TODO Auto-generated method stub
		return Curepo.findAll();
	}

	@Override
	public Customer getById(Long id) {
		// TODO Auto-generated method stub
		return Curepo.findById(id).orElse(null);
	}

	@Override
	public Customer update(Long id, Customer customer) {
		// TODO Auto-generated method stub
		Customer cus = Curepo.findById(id).orElse(null);
		if(cus!=null) {
			cus.setFullname(customer.getFullname());
			cus.setEmail(customer.getEmail());
			cus.setPhone(customer.getPhone());
			cus.setAddress(customer.getAddress());
			cus.setImage(customer.getImage());
			return Curepo.save(cus);
		}
		return null;
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		Customer customer = Curepo.findById(id) .orElseThrow(() -> new RuntimeException("Customer Not Found")); Curepo.delete(customer);
	}

}
