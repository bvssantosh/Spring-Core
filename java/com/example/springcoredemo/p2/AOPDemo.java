package com.example.springcoredemo.p2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.springcoredemo.p1.JavaContainer;

public class AOPDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			ApplicationContext context=new AnnotationConfigApplicationContext(JavaContainer.class);
			Arithmetic ob=context.getBean(Arithmetic.class);
			//System.out.println(ob.add(-10, 20));
			System.out.println(ob.add(10000,500000));
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
