package com.dao;

import java.time.LocalDate;
import java.util.List;

import com.pojo.Role;
import com.pojo.User;

public interface IUserDao {
	
	String RegisterUser(User user);
	String RegisterUserGetCurrentSession(User user);
	
	User getUserDetails(int userId);
	
	List<User> getSpecificUserDetails(LocalDate startDate, LocalDate endDate, Role userRole);
	
	String deleteUserById(int userId);
	
	String saveImage(String fileName, String email)throws Exception;
	
	String restoreImage(String fileName,int userId);
}
