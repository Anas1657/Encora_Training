package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.User;
import com.repository.UserRepository;

@Service
public class UserService {
	//@Autowired
 private  UserRepository userRepository;
 public UserService(UserRepository userRepository) {
	 this.userRepository=userRepository;
 }
 public String getUserNameById(Long id) {
	 
	 //User user=userRepository.findById(id).get();
	 
	 return userRepository.findById(id).map(User::getName)
			 .orElse("Unknown");
 }
}
