package com.example.springcoredemo.p1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.springcoredemo.p1.EmployeeBuilder.Build;
import com.example.springcoredemo.p2.Arithmetic;
import com.example.springcoredemo.p2.Arithmetic1;
import com.example.springcoredemo.p2.Validate;
import com.example.springcoredemo.p3.EmployeeDao;
import com.example.springcoredemo.p3.EmployeeService;

import org.springframework.context.annotation.*;
@EnableAspectJAutoProxy
@Configuration //tomake container
public class JavaContainer {
	@Bean
	@Lazy
	@Scope(value="singleton")
	public Holiday f1() {
		return new Holiday("Gandhi jayanthi","2 OCT");
		
		
	}
	@Bean
	public Holiday f2() {
		
		Holiday ob=new Holiday();
		ob.setHolidayname("chirstamas");
		ob.setHolidaydate("25 dec");
		return ob;
		
		
	}
	//whay is aspect,weaving,joint point,point cut,cross concern, advice
	@Bean
	public EmployeeBuilder f3() {
		Build o=new Build();
		o.empid("1001");
		o.empname("santosh");
		EmployeeBuilder ob=new EmployeeBuilder(o);
		
		return ob;
		
	//	return  new EmployeeBuilder.Build().empid("1001").empname("Rahul").build();
		
	}
	@Bean
	public Arithmetic f4() {
		return new Arithmetic1();
	}
	@Bean
	public Validate f5() {
		return new Validate();
		
	}
	@Bean
	public EmployeeDao f6() {
		return new EmployeeDao();
		
	}
	@Bean
	public EmployeeService f7() {
		return new EmployeeService();
		
	}

}
//create a builder design pattern to store employee details
