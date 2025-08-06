package com.teks.ReadingData;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.teks.Hiberbate.insertingDataBase.studentDetails;

public class readingDataFromDataBase {
	public static void main (String[]args) {
		Configuration config=new Configuration();
		config.configure("hibernate.cfg.xml");
		System.out.println("The Configuration Has Sucessfully Created...");
		
		config.addAnnotatedClass(studentDetails.class);
		
		studentDetails sd=new studentDetails();
		sd.getDetails();
		
		SessionFactory sf;
		sf=config.buildSessionFactory();
		System.out.println("Build Session Sucessfully Created...");
		
		Session session=sf.openSession();
		System.out.println("Session Has been Sucessfully Created...");
		
		session.beginTransaction();
		session.load(studentDetails.class, 1);		
		session.getTransaction().commit();
		System.out.println("The Data Has  been Sucessfully Saved...");
		session.close();
	}

}
