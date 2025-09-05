package com.java.spring.boot.controller;

import com.java.spring.boot.dto.UserDto;
import com.java.spring.boot.entity.User;
import com.java.spring.boot.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
public class AuthController {

	@Autowired
	private UserService userService;

	// Home Page
	@GetMapping("/index")
	public String home() {
		return "index";
	}

	// Login Page
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	// Registration Form
	@GetMapping("/register")
	public String showRegistrationForm(Model model) {
		UserDto user = new UserDto();
		model.addAttribute("user", user);
		return "register";
	}

	// Handle Registration
	@PostMapping("/register/save")
	public String registration(@Valid @ModelAttribute("user") UserDto userDto, BindingResult result, Model model) {

		User existing = userService.findUserByEmail(userDto.getEmail());

		if (existing != null) {
			result.rejectValue("email", null, "There is already an account registered with that email");
		}

		if (result.hasErrors()) {
			model.addAttribute("user", userDto);
			return "register";
		}

		userService.saveUser(userDto);
		return "redirect:/register?success";
	}

	// List of Users (only for logged-in users)
	@GetMapping("/users")
	public String listRegisteredUsers(Model model) {
		List<UserDto> users = userService.findAllUsers();
		model.addAttribute("users", users);
		return "users";
	}

	// Logout - handled by Spring Security mapping
	@GetMapping("/logout-success")
	public String logoutPage() {
		return "logout";
	}
}
