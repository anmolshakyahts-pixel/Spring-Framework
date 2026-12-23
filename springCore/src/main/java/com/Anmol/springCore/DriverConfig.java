package com.Anmol.springCore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
//import org.springframework.context.annotation.Scope;

@Configuration
public class DriverConfig {
     @Bean(name ="d1")
    // @Scope(scopeName ="prototype")
	public Driver getDriver() {
		Driver d = new Driver("cdac" ,"cdac ","localhost//mysql:3306","com.mysql.java.Driver" );
				return d;
	}
     @Bean(name="d2")
     @Primary
     public Driver getDriver1() {
 		Driver d = new Driver("cdac" ,"cdac ","localhost//mysql:3306","com.mysql.java.Driver" );
 				return d;
 	}

}
