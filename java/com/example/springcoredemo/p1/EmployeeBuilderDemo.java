package com.example.springcoredemo.p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmployeeBuilderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context=new AnnotationConfigApplicationContext(JavaContainer.class);
		EmployeeBuilder ob=context.getBean(EmployeeBuilder.class);
		ob.display();
		
	}

}
