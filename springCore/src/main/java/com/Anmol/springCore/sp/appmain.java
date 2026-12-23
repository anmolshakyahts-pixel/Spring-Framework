package com.Anmol.springCore.sp;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class appmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context =new ClassPathXmlApplicationContext("com/Anmol/springCore/sp/spring.xml");
		User u =(User)context.getBean("u1");
		System.out.println(u);
		User u1=(User)context.getBean("u2");
		System.out.println(u1);
		

	}

}
