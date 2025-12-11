package com.example.springcoredemo.p3;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeDao {
	Session session=null;
	public EmployeeDao() {
		SessionFactory sessionfactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		session = sessionfactory.openSession();
	}
	public void addEmployee(EmployeeEntity em) throws Exception {
		Transaction ts = session.beginTransaction();
		session.save(em);
		ts.commit();
	}

}
