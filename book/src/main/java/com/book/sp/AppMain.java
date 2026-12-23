package com.book.sp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context =new ClassPathXmlApplicationContext("com/book/sp/conf.xml");
		Book u =(Book)context.getBean("a2");
		System.out.println(u);
	}

}
