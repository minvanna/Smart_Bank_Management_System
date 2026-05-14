package com.bank.example.Smart.Banking.Management.System.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.example.Smart.Banking.Management.System.entity.Transaction;
import com.bank.example.Smart.Banking.Management.System.repository.TransactionRepository;
import com.bank.example.Smart.Banking.Management.System.service.TransactionService;
@Service
public class TransactionServiceImpl implements TransactionService{
	@Autowired
	private TransactionRepository TranRepo;

	@Override
	public List<Transaction> getAll() {
		// TODO Auto-generated method stub
		return TranRepo.findAll();
	}

}
