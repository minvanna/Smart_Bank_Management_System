package com.bank.example.Smart.Banking.Management.System.service;

import java.util.List;

import com.bank.example.Smart.Banking.Management.System.entity.User;

public interface UserService {
	User create(User user);
	List<User> getAll();
	User getById(Long id);
	User update(Long id,User user);
	void delete(Long id);

}
