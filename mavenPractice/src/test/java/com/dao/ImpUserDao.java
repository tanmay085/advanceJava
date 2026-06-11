package com.dao;

import com.pojo.Role;
import com.pojo.User;

import org.apache.commons.io.FileUtils;
import org.hibernate.*;
import static com.utils.HibernateUtils.getFactory;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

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
			
			
		} catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return user;
	}

	@Override
	public List<User> getSpecificUserDetails(LocalDate startDate, LocalDate endDate, Role userRole) {
		Session session=getFactory().getCurrentSession();
		Transaction tx=session.beginTransaction();
		String sql="select new com.pojo.User(name, email, password) from User where regDate between :start_date and  :end_date and userRole=:user_role ";
		List<User> users=null;
		try {
			users=session.createQuery(sql,User.class)
					.setParameter("start_date", startDate)
					.setParameter("end_date", endDate)
					.setParameter("user_role", userRole)
					.getResultList();
					
			tx.commit();
			
		} catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return users;
	}

	@Override
	public String deleteUserById(int userId) {
		Session session=getFactory().getCurrentSession();
		Transaction tx=session.beginTransaction();
		String msg="user faild to delete ";
		try {
			User user=session.find(User.class, userId);
			if(user!=null) {
				msg="user successfully deleted";
				session.remove(user);
			}
			tx.commit();
			
		} catch (RuntimeException e) {
			// TODO: handle exception
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return msg;
	}

	@Override
	public String saveImage(String fileName, String email) throws Exception{
		Session session=getFactory().getCurrentSession();
		Transaction tx=session.beginTransaction();
		String jpql="select u from User u where email=:em";
		String msg="failed to save image";
		try {
			User user=session.createQuery(jpql,User.class)
					.setParameter("em", email)
					.getSingleResult();
			File file=new File(fileName);
			if(file.exists() && file.isFile() && file.canRead()) {
				user.setImage(FileUtils.readFileToByteArray(file));
				msg="successfully saved the image";
			}
			tx.commit();
			
			
		} catch (Exception e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return msg;
	}

	@Override
	public String restoreImage(String fileName, int userId) {
		Session session=getFactory().getCurrentSession();
		Transaction tx=session.beginTransaction();
		String msg="failed to restore image";
		
		try {
			User user=session.find(User.class,userId);
			byte[]imageDate=user.getImage();
			if(user!=null) {
				FileUtils.writeByteArrayToFile(new File(fileName), imageDate);
				msg="successfully restore";
			}
			tx.commit();
		} catch (Exception e) {
			// TODO: handle exception
		}
		return msg;
	}

}
