package com.bank.example.Smart.Banking.Management.System.service.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.example.Smart.Banking.Management.System.entity.Account;
import com.bank.example.Smart.Banking.Management.System.entity.Transaction;
import com.bank.example.Smart.Banking.Management.System.entity.TransactionStatus;
import com.bank.example.Smart.Banking.Management.System.entity.TransactionType;
import com.bank.example.Smart.Banking.Management.System.repository.AccountRepository;
import com.bank.example.Smart.Banking.Management.System.repository.TransactionRepository;
import com.bank.example.Smart.Banking.Management.System.service.AccountService;
@Service
public class AccountServiceImpl implements AccountService{
	@Autowired
	private AccountRepository Acrepo;
	@Autowired
	private TransactionRepository Trepo;

	@Override
	public Account create(Account account) {
		// TODO Auto-generated method stub
		return Acrepo.save(account);
	}

	@Override
	public List<Account> getAll() {
		// TODO Auto-generated method stub
		return Acrepo.findAll();
	}

	@Override
	public Account getById(Long id) {
		// TODO Auto-generated method stub
		return Acrepo.findById(id).orElse(null);
	}

	@Override
	public Account deposit(Long id, double amount) {
		// TODO Auto-generated method stub
		Account account = Acrepo.findById(id).orElse(null);
		if(account ==  null) {
			throw new RuntimeErrorException(null, "Account Not Found");
		}
		if(amount <= 0) {
			throw new RuntimeErrorException(null, "Account than 0");
		}
		account.setBalance(account.getBalance() + amount);
		Acrepo.save(account);
		
		
	    // ✅ Save Transaction
	    Transaction transaction = new Transaction();
	    transaction.setTransaction_id("TXN-" + System.currentTimeMillis()); 
	    transaction.setType(TransactionType.DEPOSIT);
	    transaction.setStatus(TransactionStatus.SUCCESS);                    
	    transaction.setAmount(amount);
	    transaction.setTransactionDate(LocalDateTime.now());
	    transaction.setAccount(account);
	    Trepo.save(transaction);

	    return account;
	    
	    
	}

	@Override
	public Account withdraw(Long id, double amount) {
		// TODO Auto-generated method stub
		Account account = Acrepo.findById(id).orElse(null);
		if(account == null) {
			throw new RuntimeErrorException(null, "Account Not Found");
		}
		if(amount <= 0) {
			throw new RuntimeErrorException(null, "Amount than 0");
		}
		if(account.getBalance() <= amount) {
			throw new RuntimeErrorException(null, "Not Balance");
		}
		account.setBalance(account.getBalance() - amount);
		Acrepo.save(account);
		
	    Transaction transaction = new Transaction();
	    transaction.setTransaction_id("TXN-" + System.currentTimeMillis()); 
	    transaction.setType(TransactionType.WITHDRAW);
	    transaction.setStatus(TransactionStatus.SUCCESS);                    
	    transaction.setAmount(amount);
	    transaction.setTransactionDate(LocalDateTime.now());
	    transaction.setAccount(account);
	    Trepo.save(transaction);

	    return account;
	}

	@Override
	public String transfer(Long fromAccountId, Long toAccountId, double amount) {
	    Account fromAccount = Acrepo.findById(fromAccountId).orElse(null);
	    Account toAccount = Acrepo.findById(toAccountId).orElse(null);

	    if (fromAccount == null) throw new RuntimeException("From Account Not Found!");
	    if (toAccount == null) throw new RuntimeException("To Account Not Found!");

	    if (fromAccount.getBalance() < amount) throw new RuntimeException("Insufficient Balance!");

	    if (amount <= 0) throw new RuntimeException("Amount Must Be Greater Than 0!");

	    fromAccount.setBalance(fromAccount.getBalance() - amount);
	    Acrepo.save(fromAccount);

	    toAccount.setBalance(toAccount.getBalance() + amount);
	    Acrepo.save(toAccount);

	    Transaction fromTransaction = new Transaction();
	    fromTransaction.setTransaction_id("TXN-" + System.currentTimeMillis());
	    fromTransaction.setType(TransactionType.WITHDRAW);
	    fromTransaction.setStatus(TransactionStatus.SUCCESS);
	    fromTransaction.setAmount(amount);
	    fromTransaction.setTransactionDate(LocalDateTime.now());
	    fromTransaction.setAccount(fromAccount);
	    Trepo.save(fromTransaction);

	    Transaction toTransaction = new Transaction();
	    toTransaction.setTransaction_id("TXN-" + System.currentTimeMillis());
	    toTransaction.setType(TransactionType.DEPOSIT);
	    toTransaction.setStatus(TransactionStatus.SUCCESS);
	    toTransaction.setAmount(amount);
	    toTransaction.setTransactionDate(LocalDateTime.now());
	    toTransaction.setAccount(toAccount);
	    Trepo.save(toTransaction);

	    return "Transfer Success! " + amount + "$ from Account "
	        + fromAccountId + " to Account " + toAccountId;
	}

}
