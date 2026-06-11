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
			
			User user=new User("sahil", "sahil@gmial.com", "11111", "11111", Role.CUSTOMER, 10000, LocalDate.now());
			userDao.RegisterUserGetCurrentSession(user);
			userDao.RegisterUserGetCurrentSession(
				    new User("Rahul", "rahul@gmail.com", "22222", "22222",
				            Role.CUSTOMER, 15000, LocalDate.of(2025, 2, 10)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Amit", "amit@gmail.com", "33333", "33333",
				            Role.CUSTOMER, 20000, LocalDate.of(2025, 3, 5)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Priya", "priya@gmail.com", "44444", "44444",
				            Role.CUSTOMER, 25000, LocalDate.of(2025, 4, 20)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Neha", "neha@gmail.com", "55555", "55555",
				            Role.CUSTOMER, 30000, LocalDate.of(2025, 5, 12)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Rohit", "rohit@gmail.com", "66666", "66666",
				            Role.CUSTOMER, 35000, LocalDate.of(2025, 6, 18)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Pooja", "pooja@gmail.com", "77777", "77777",
				            Role.CUSTOMER, 40000, LocalDate.of(2025, 7, 25)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Vikas", "vikas@gmail.com", "88888", "88888",
				            Role.CUSTOMER, 45000, LocalDate.of(2025, 8, 30)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Sneha", "sneha@gmail.com", "99999", "99999",
				            Role.CUSTOMER, 50000, LocalDate.of(2025, 9, 14)));

				userDao.RegisterUserGetCurrentSession(
				    new User("Karan", "karan@gmail.com", "10101", "10101",
				            Role.CUSTOMER, 55000, LocalDate.of(2025, 10, 22)));
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
