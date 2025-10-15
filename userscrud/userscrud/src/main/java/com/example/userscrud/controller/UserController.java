package com.example.userscrud.controller;

import com.example.userscrud.entity.User;
import com.example.userscrud.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*")
public class UserController {
	private final UserService service;
	
	public UserController(UserService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<User> getAllUSers() {
		return service.getAllUsers();
	}
	
	@GetMapping("/{id}")
	public User getUSer(@PathVariable Long id) {
		return service.getUSerByID(id);
	}
	
	@PostMapping
	public User createUser(@RequestBody User user) {
		return service.createUser(user);
	}
	
	@PutMapping("/{id}")
	public User updateUser(@PathVariable Long id, @RequestBody User user) {
		return service.updateUser(id, user);
	}
	
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {
		return service.deleteUser(id)
				? "User deleted successfully!"
				: "User not found!";
	}
}
