package com.utils;


import org.hibernate.cfg.Configuration;
import org.hibernate.*;


public class HibernateUtils {
	
	private static SessionFactory sessionFactory;
	
	static{
		
		sessionFactory=new Configuration().configure().buildSessionFactory();
	}
	
	
	public static SessionFactory getFactory() {
		return sessionFactory;
	}
	

}
