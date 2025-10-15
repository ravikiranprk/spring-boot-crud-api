package com.example.userscrud.service;

import com.example.userscrud.entity.User;
import com.example.userscrud.repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
	@Autowired
	private final UserRepo repo;
	
	public UserService(UserRepo repo) {
		this.repo = repo;
	}
	
	public List<User> getAllUsers() {
		return repo.findAll();
	}
	
	public User getUSerByID(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public User createUser(User user) {
		return repo.save(user);
	}
	
	public User updateUser(Long id, User newUser) {
		return repo.findById(id)
				.map(user -> {
					user.setName(newUser.getName());
					user.setEmail(newUser.getEmail());
					user.setPassword(newUser.getPassword());
					return repo.save(user);
				}).orElse(null);
	}
	
	public boolean deleteUser(Long id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
	}
}
