package com.dao;

import com.pojo.User;
import org.hibernate.*;
import static com.utils.HibernateUtils.getFactory;

public class ImpUserDao implements IUserDao {

	@Override
	public String RegisterUser(User user) {
		Session session=getFactory().openSession();
		Transaction tx=session.beginTransaction();
		
		try {
			session.persist(user);
			tx.commit();
			
			
		} catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		} finally {
			if(session!=null) {
				session.close();
			}
		}
		return "successfully register";
	}

	@Override
	public String RegisterUserGetCurrentSession(User user) {
		Session session=getFactory().getCurrentSession();
		Transaction tx=session.beginTransaction();
		try {
			session.persist(user);
			tx.commit();
			
		} catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		
		return "successfully register";
	}

	@Override
	public User getUserDetails(int userId) {
		 
		User user=null;
		
		Session session=getFactory().getCurrentSession();
		Transaction tx=session.beginTransaction();
		try {
			
			user=session.find(User.class, userId);
			tx.commit();
			
			
		} catch (Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return user;
	}

}
