package com.bank.example.Smart.Banking.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.example.Smart.Banking.Management.System.entity.Account;
import com.bank.example.Smart.Banking.Management.System.service.AccountService;

@RestController
@RequestMapping("/accountcontroller")
public class AccountController {
	@Autowired
	private AccountService Acservice;
	@PostMapping("account")
	public Account create(@RequestBody Account account) {
		return Acservice.create(account);
		
	}
	@GetMapping
	public List<Account> getAll(){
		return Acservice.getAll();
		
	}
	@GetMapping("/getid/{id}")
	public Account getById(@PathVariable Long id) {
		return Acservice.getById(id);
		
	}
	@PutMapping("/deposit/{id}")
	public Account deposit(@PathVariable Long id,@RequestParam Double amount) {
		return Acservice.deposit(id, amount);
		
	}
	@PutMapping("/withdraw/{id}")
	public Account withdraw(@PathVariable Long id,@RequestParam Double amount) {
		return Acservice.withdraw(id, amount);
		
	}
	@PostMapping("/transfer")
	public String transfer(
	    @RequestParam Long fromAccountId,
	    @RequestParam Long toAccountId,
	    @RequestParam double amount) {
	    return Acservice.transfer(fromAccountId, toAccountId, amount);
	}

}
