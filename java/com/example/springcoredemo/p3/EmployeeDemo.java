package com.example.springcoredemo.p3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.springcoredemo.p1.JavaContainer;

public class EmployeeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		ApplicationContext context=new AnnotationConfigApplicationContext(JavaContainer.class);
		EmployeeService ob=context.getBean(EmployeeService.class);
		EmployeeEntity entity=new EmployeeEntity();
		entity.setEmpid("123");
		entity.setEmpname("santosh");
		ob.addEmployee(entity);
		System.out.println("employee added");
		}catch(Exception e) {
			
		}

	}

}
