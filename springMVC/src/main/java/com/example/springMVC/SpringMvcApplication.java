package com.example.springMVC;

import java.util.List;

import java.util.Optional;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import entits.Employee;
import reposity.EmployeeRepository1;



@SpringBootApplication
public class SpringMvcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringMvcApplication.class, args);
		EmployeeRepository1 er = context.getBean(EmployeeRepository1.class);
		System.out.println(er);
		Employee e = new Employee();
		e.setId(1);
		e.setName("Anmol");
		e.setSalary(999999999);
       	er.save(e);
       	
       	List<Employee> list =List.of();
       	er.saveAll(list);
	  

        Optional<Employee> opt=er.findById(1L);
    	if(opt.isPresent()) {
    		Employee emp=opt.get();
    		System.out.println(emp);
	}
	 
	
	}

}
