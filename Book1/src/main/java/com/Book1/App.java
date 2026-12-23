package com.Book1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context=new
    			AnnotationConfigApplicationContext(confi.class);
    	
    			        ((AbstractApplicationContext) context).registerShutdownHook();
    			        BookUser c=context.getBean(BookUser.class);
    			        System.out.println(c);
}}
