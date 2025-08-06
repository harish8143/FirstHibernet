package com.teks.Hiberbate.MainMethod;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.teks.Hiberbate.insertingDataBase.studentDetails;

public class HibernateMainMethod {
	public static void main (String[]args) {
		Configuration config =new Configuration();
		config.configure("hibernate.cfg.xml");
		
		config.addAnnotatedClass(studentDetails.class);
		studentDetails sd=new studentDetails(2,"TonyStark",767.09);
		System.out.println("This is the Configuration method");
		
		SessionFactory sf;
		sf=config.buildSessionFactory();
		System.out.println("Session Factory Created Sucesfully...");
		
		Session session =sf.openSession();
		System.out.println("Session Created Sucessfully...");
		
		session.beginTransaction();
		session.save(sd);
		
		session.getTransaction().commit();
		System.out.println("The Data Has been Saved...");
		session.close();
		
	}

}
