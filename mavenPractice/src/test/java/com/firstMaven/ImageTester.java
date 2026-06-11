package com.firstMaven;

import com.dao.ImpUserDao;

public class ImageTester {
	public static void main(String[] args) {
		ImpUserDao userDao=new ImpUserDao();
		try {
			//System.out.println(userDao.saveImage("C:\\java\\image\\root.jpeg", "gaurav@gmial.com"));
			System.out.println(userDao.restoreImage("C:\\java\\restore_image\\root.jpeg", 1));
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
