package com.bank.example.Smart.Banking.Management.System.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.example.Smart.Banking.Management.System.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{
	List<Transaction> findByAccountId(Long id);

}
