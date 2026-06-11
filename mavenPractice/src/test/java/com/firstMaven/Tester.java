package com.firstMaven;

import java.time.LocalDate;
import java.util.List;

import com.dao.ImpUserDao;
import com.pojo.Role;
import com.pojo.User;

public class Tester {
	public static void main(String[] args) {
		
		ImpUserDao userdao=new ImpUserDao();
		
		List<User>users=userdao.getSpecificUserDetails(LocalDate.parse("2025-02-10"), LocalDate.parse("2025-10-10"), Role.CUSTOMER);
		
		users.forEach(u->System.out.println(u));
	}

}
