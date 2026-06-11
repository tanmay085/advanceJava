package AdvanceHibernate.AdvanceHibernate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;

import static dbUtils.DBUtils.getFactory;
import org.junit.jupiter.api.Test;

public class AppTest {
	public static void main(String[] args) {
		
		try (SessionFactory sessionFactory = getFactory()) {
			
			System.out.println(sessionFactory);
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
   
}
