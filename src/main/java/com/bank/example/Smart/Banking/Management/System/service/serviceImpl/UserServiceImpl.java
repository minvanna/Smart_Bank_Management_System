package com.bank.example.Smart.Banking.Management.System.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.example.Smart.Banking.Management.System.entity.User;
import com.bank.example.Smart.Banking.Management.System.repository.UserRepository;
import com.bank.example.Smart.Banking.Management.System.service.UserService;
@Service
public class UserServiceImpl implements UserService{
	@Autowired
	private UserRepository Urepo;

	@Override
	public User create(User user) {
		// TODO Auto-generated method stub
		return Urepo.save(user);
	}

	@Override
	public List<User> getAll() {
		// TODO Auto-generated method stub
		return Urepo.findAll();
	}

	@Override
	public User getById(Long id) {
		// TODO Auto-generated method stub
		return Urepo.findById(id).orElse(null);
	}

	@Override
	public User update(Long id, User user) {
		// TODO Auto-generated method stub
		User users = Urepo.findById(id).orElse(null);
		if(users!=null) {
			users.setUsername(user.getUsername());
			users.setPassword(user.getPassword());
            users.setRole(user.getRole());       
            users.setStatus(user.getStatus()); 
			return Urepo.save(users);
		}
		return null;
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		Urepo.deleteById(id);
		
	}

}
