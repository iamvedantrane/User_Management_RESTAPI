package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.Entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.uemail = :uemail, u.upassword = :upassword, u.age = :age WHERE u.uname = :uname")
	void updateUser(@Param("uname") String uname, @Param("upassword") String upassword, @Param("uemail") String uemail,
			@Param("age") Integer age);

}
