package com.example.springcoredemo.p2;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;

@Aspect
@Order(0)//if multiple aspects are there this should execute first(weaving)
public class Validate {
	@Before("execution(* *.*(Integer,Integer))")
	public void valid(JoinPoint arg) throws IllegalArgumentException{
		for(Object x:arg.getArgs()) {
			if((Integer) x<0) {
				throw new IllegalArgumentException("Negative numbers not supported");
			}
		}
	}
	@AfterReturning(pointcut="execution(* *.*(Integer,Integer))",returning="abc")
	public void validate2(Object abc) throws IllegalArgumentException{
		
			
			if((Integer) abc>100000) {
				throw new IllegalArgumentException("Amount should not be greater that one lakh");
			}
		
	}

}
