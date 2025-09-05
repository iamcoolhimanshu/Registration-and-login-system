package com.java.spring.boot.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.java.spring.boot.dto.UserDto;
import com.java.spring.boot.entity.Role;
import com.java.spring.boot.entity.User;
import com.java.spring.boot.repository.RoleRepository;
import com.java.spring.boot.repository.UserRepository;
import com.java.spring.boot.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	@Transactional
	public void saveUser(UserDto userDto) {
		User user = new User();
		user.setFirstName(userDto.getFirstName().trim());
		user.setLastName(userDto.getLastName().trim());
		user.setEmail(userDto.getEmail().trim().toLowerCase());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));

		// choose a role (change as needed). We'll ensure ROLE_USER exists.
		Role role = roleRepository.findByName("ROLE_USER");
		if (role == null) {
			role = createRoleIfNotFound("ROLE_USER");
		}
		user.setRoles(Arrays.asList(role));

		userRepository.save(user);
	}

	private Role createRoleIfNotFound(String name) {
		Role role = new Role();
		role.setName(name);
		return roleRepository.save(role);
	}

	@Override
	public User findUserByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	@Override
	public List<UserDto> findAllUsers() {
		List<User> users = userRepository.findAll();
		return users.stream().map(this::mapToUserDto).collect(Collectors.toList());
	}

	private UserDto mapToUserDto(User user) {
		UserDto dto = new UserDto();
		dto.setId(user.getId());
		dto.setFirstName(user.getFirstName());
		dto.setLastName(user.getLastName());
		dto.setEmail(user.getEmail());
		// password not returned
		return dto;
	}
}
