package com.Service;

import java.util.List;
import java.util.Optional;

import com.DTO.GetDeleteUserDTO;
import com.DTO.RegisterUserDTO;
import com.Entity.User;

public interface UserService {

	void saveUser(RegisterUserDTO userdto);

	Optional<User> getUser(Integer uid);

	void deleteUser(GetDeleteUserDTO deluserdto);

	List<User> getUsers();

	void updateUser(RegisterUserDTO updateuserdto);

}
