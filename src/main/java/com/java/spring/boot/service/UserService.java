package com.java.spring.boot.service;

import java.util.List;
import com.java.spring.boot.dto.UserDto;
import com.java.spring.boot.entity.User;

public interface UserService {
	void saveUser(UserDto userDto);

	User findUserByEmail(String email);

	List<UserDto> findAllUsers();
}
