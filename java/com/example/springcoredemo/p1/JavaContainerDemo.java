package com.example.springcoredemo.p1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JavaContainerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context=new AnnotationConfigApplicationContext(JavaContainer.class);
//		Holiday ob=context.getBean(Holiday.class);
		Holiday ob=(Holiday) context.getBean("f1");
		ob.display();
		ob=(Holiday) context.getBean("f2");
		ob.display();
		

	}

}
