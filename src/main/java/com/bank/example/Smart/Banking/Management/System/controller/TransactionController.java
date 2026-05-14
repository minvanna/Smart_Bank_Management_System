package com.bank.example.Smart.Banking.Management.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.example.Smart.Banking.Management.System.entity.Transaction;
import com.bank.example.Smart.Banking.Management.System.service.TransactionService;

@RestController
@RequestMapping("/transactioncontroller")
public class TransactionController {
	@Autowired
	private TransactionService TranService;
	@GetMapping
	public List<Transaction> getAll(){
		return TranService.getAll();
		
	}

}
