package com.example.userscrud.repository;
import com.example.userscrud.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
	
}
