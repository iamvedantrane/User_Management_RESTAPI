package com.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.DTO.GetDeleteUserDTO;
import com.DTO.RegisterUserDTO;
import com.Entity.User;
import com.Enums.UserStatus;
import com.Repository.UserRepo;

@Service
public class UserServiceIMPL implements UserService {

	@Autowired
	UserRepo ur;

	@Override
	@CacheEvict(value = "users", allEntries = true)
	public void saveUser(RegisterUserDTO userdto) {
		User u = new User();
		u.setUname(userdto.getUname());
		u.setUpassword(userdto.getUpassword());
		u.setUemail(userdto.getUemail());
		u.setAge(userdto.getAge());

		u.setUsers(UserStatus.Active);

		ur.save(u);
	}

	@Override
	@Cacheable(value = "user", key = "#uid")
	public Optional<User> getUser(Integer uid) {
		return ur.findById(uid);
	}

	@Override
	@Caching(evict = { @CacheEvict(value = "user", key = "#deluserdto.uid"),
			@CacheEvict(value = "users", allEntries = true) })
	public void deleteUser(GetDeleteUserDTO deluserdto) {
		ur.deleteById(deluserdto.getUid());
	}

	@Override
	@Cacheable(value = "users")
	public List<User> getUsers() {
		List<User> user = ur.findAll();
		return user;
	}

	@CachePut(value = "user", key = "#updateuserdto.uname")
	@CacheEvict(value = "users", allEntries = true)
	public void updateUser(RegisterUserDTO updateuserdto) {
		ur.updateUser(updateuserdto.getUname(), updateuserdto.getUpassword(), updateuserdto.getUemail(),
				updateuserdto.getAge());
	}
}
