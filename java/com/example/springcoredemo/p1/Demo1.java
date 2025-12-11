package com.example.springcoredemo.p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			ApplicationContext context=new ClassPathXmlApplicationContext("container.xml");//it is going to open container
			Holiday ob=(Holiday) context.getBean("a1");//ioc getting the object not created
			ob.display();
			ob=(Holiday) context.getBean("a2");
			ob.display();
		}catch(Exception e) {
			
		}

	}

}
