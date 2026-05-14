package com.bank.example.Smart.Banking.Management.System.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.example.Smart.Banking.Management.System.entity.User;



public interface UserRepository extends JpaRepository<User, Long>{
	Optional<User> findById(Long id);

}
