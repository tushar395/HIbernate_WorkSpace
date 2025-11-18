package com;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mainapp {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
				employee E= new devloper(101, "tushar");
				employee E2= new manager(5);
				employee E3=new devloper(102,"Sachin");
				employee E4=new SalsesManager(10100);

				

//				employee E3= new SalsesManager();

				
				Configuration cfg=new Configuration();
				cfg.configure("configa.xml");
				SessionFactory factory=cfg.buildSessionFactory();
				Session session=factory.openSession();
				Transaction tr=session.beginTransaction();
				
				session.persist(E);
				session.persist(E2);
				session.persist(E3);
				session.persist(E4);
				tr.commit();
				session.close();
		
	}

}
