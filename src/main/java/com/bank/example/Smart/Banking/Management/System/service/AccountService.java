package com.bank.example.Smart.Banking.Management.System.service;

import java.util.List;

import com.bank.example.Smart.Banking.Management.System.entity.Account;

public interface AccountService {
	Account create(Account account);
	List<Account> getAll();
	Account getById(Long id);
	//Deposit Windraw
    Account deposit(Long id, double amount);    // ✅ ដាក់លុយ
    Account withdraw(Long id, double amount);   // ✅ ដកលុយ
    String transfer(Long fromAccountId,Long toAccountId,double amount);

}
