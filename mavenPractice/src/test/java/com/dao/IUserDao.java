package com.dao;

import com.pojo.User;

public interface IUserDao {
	
	String RegisterUser(User user);
	String RegisterUserGetCurrentSession(User user);
	
	User getUserDetails(int userId);

}
