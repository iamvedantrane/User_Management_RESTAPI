package com.Controller;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.GetDeleteUserDTO;
import com.DTO.RegisterUserDTO;
import com.Entity.User;
import com.Service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/user/v1")
@Tag(name = "User Management", description = "Operations related to users")
public class HomeController {

	@Autowired
	private UserService us;

	@PostMapping("/registerUser")
	@Operation(summary = "Register a user", description = "Register a new user in the system", tags = {
			"User Registration" })
	public String registerUser(@Valid @RequestBody RegisterUserDTO regiuserdto) {
		us.saveUser(regiuserdto);
		return "User Registered Successfully!";
	}

	@GetMapping("/getUser")
	@Operation(summary = "Get user details", description = "Fetch details of a specific user", tags = {
			"User Retrieval" })
	public Optional<User> getUser(@Valid @RequestParam("uid") Integer uid) {
		return us.getUser(uid);
	}

	@GetMapping("/getUsers")
	@Operation(summary = "Get all users", description = "Fetch all registered users", tags = { "User Retrieval" })
	public List<User> getUsers() {
		return us.getUsers();
	}

	@DeleteMapping("/deleteUser")
	@Operation(summary = "Delete a user", description = "Delete a user by ID or email", tags = { "User Deletion" })
	public String deleteUser(@Valid @RequestBody GetDeleteUserDTO deluserdto) {
		us.deleteUser(deluserdto);
		return "User Delete Successfully!";
	}

	@PutMapping("/updateUser")
	@Operation(summary = "Update user details", description = "Update an existing user's details", tags = {
			"User Update" })
	public String updateUser(@Valid @RequestBody RegisterUserDTO updateuserdto) {
		us.updateUser(updateuserdto);
		return "User Update Successfully!";
	}
}
