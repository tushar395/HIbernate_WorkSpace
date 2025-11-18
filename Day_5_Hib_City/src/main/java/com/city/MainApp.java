package com.city;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.criteria.CriteriaBuilder;



public class MainApp { 	
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("Configaaa.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session ses = factory.openSession();
        Transaction tr = ses.beginTransaction();
        CriteriaBuilder cbuilder = ses.getCriteriaBuilder();
        
        
        
        
             

        
		tr.commit();
		
    }
}
