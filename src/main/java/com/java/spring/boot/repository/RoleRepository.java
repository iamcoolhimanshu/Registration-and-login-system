package com.java.spring.boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.java.spring.boot.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{
	
	Role findByName(String name);

}
