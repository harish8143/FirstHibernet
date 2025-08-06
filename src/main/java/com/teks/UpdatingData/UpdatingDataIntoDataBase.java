package com.teks.UpdatingData;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.teks.Hiberbate.insertingDataBase.studentDetails;

public class UpdatingDataIntoDataBase {
	public static void main (String[]args) {
		Configuration config =new Configuration();
		config.configure();
		System.out.println("Configuration Has been Sucessfully Updated...");
		config.addAnnotatedClass(studentDetails.class);
		
		studentDetails sd=new studentDetails(2);
		sd.setS_Name("Updated");
		
		SessionFactory sf;
		sf=config.buildSessionFactory();
		System.out.println("Build Session Has been Sucessfully Created...");
		
		Session session =sf.openSession();
		System.out.println("Session Has been Sucessfully Created... ");
		
		session.beginTransaction();
		session.update(sd);
		session.getTransaction().commit();
		System.out.println("The Data Has been Sucessfully Saved...");
		session.close();
	}

}
