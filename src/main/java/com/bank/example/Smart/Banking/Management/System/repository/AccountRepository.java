package com.bank.example.Smart.Banking.Management.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.example.Smart.Banking.Management.System.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}
