package com.Anmol.springCore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new AnnotationConfigApplicationContext(DriverConfig.class);
       Driver d =context.getBean(Driver.class);
       System.out.println(d);
       Driver d1=(Driver)context.getBean("d1");
       System.out.println(d);
    }
}
