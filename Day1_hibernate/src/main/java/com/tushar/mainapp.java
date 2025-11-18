package com.tushar;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mainapp {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Userid user= new Userid("Sachin", "12");
		
		Configuration cfg=new Configuration();
		cfg.configure("NewFile.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tr=session.beginTransaction();
		
		session.persist(user);
		tr.commit();
		session.close();
		

	}


}




	
