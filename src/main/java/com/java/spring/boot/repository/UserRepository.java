package com.java.spring.boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.java.spring.boot.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	User findByEmail(String email);

}
