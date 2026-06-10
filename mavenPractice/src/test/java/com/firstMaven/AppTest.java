package com.firstMaven;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import org.hibernate.*;

import com.dao.ImpUserDao;
import com.pojo.Role;
import com.pojo.User;
import com.utils.HibernateUtils;

public class AppTest {
	public static void main(String[] args) {
		HibernateUtils hibernateUtils=new HibernateUtils();
		ImpUserDao userDao=new ImpUserDao();
		try(SessionFactory sessionFactory= hibernateUtils.getFactory();) {
			System.out.println(sessionFactory);
			
			//User user=new User("sahil", "sahil@gmial.com", "11111", "11111", Role.CUSTOMER, 10000, LocalDate.now());
			//userDao.RegisterUserGetCurrentSession(user);
			User user=userDao.getUserDetails(1);
			System.out.println(user.getEmail());
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
