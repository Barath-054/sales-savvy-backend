package com.example.demo.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entities.User;
import com.example.demo.repos.UserRepository;

@Service
public class UserService {

	private UserRepository userRepository;
	
	private final BCryptPasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = new BCryptPasswordEncoder();
	}
	
	public User registerUser(User user) {
		
		if(userRepository.findByusername(user.getUsername()).isPresent())
			throw new RuntimeException("Username is already taken");
		
		if(userRepository.findByemail(user.getEmail()).isPresent())
			throw new RuntimeException("Email is already registered");
		
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userRepository.save(user);
	}
	
	
	
	
	
}
