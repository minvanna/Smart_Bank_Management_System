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

import com.bank.example.Smart.Banking.Management.System.entity.User;
import com.bank.example.Smart.Banking.Management.System.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService Uservice;
	@PostMapping("/user")
	public User create(@RequestBody User user) {
		return Uservice.create(user);
		
	}
	@GetMapping
	public List<User> getAll(){
		return Uservice.getAll();
		
	}
	@GetMapping("/{id}")
	public User getById(@PathVariable Long id) {
		return Uservice.getById(id);
		
	}
	@PutMapping("/{id}")
	public User update(@PathVariable Long id,@RequestBody User user) {
		return Uservice.update(id, user);
		
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		Uservice.delete(id);
	}

}
