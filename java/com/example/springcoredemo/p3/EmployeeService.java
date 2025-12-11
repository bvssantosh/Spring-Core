package com.example.springcoredemo.p3;

import org.springframework.beans.factory.annotation.Autowired;

public class EmployeeService {
	@Autowired//automatically injection(this will do task of application context and context.getbean
	EmployeeDao dao;
	public void addEmployee(EmployeeEntity ob) throws Exception{
		if(ob.getEmpname().equals("")) {
			throw new Exception("Name cannot be null");
			
		}
		dao.addEmployee(ob);
		
	}
}
