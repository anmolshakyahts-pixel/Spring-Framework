package com.Anmol.springCore;

public class Driver {
String username;
String password;
String URL;
String driverName;
public Driver(String username, String password, String uRL, String driverName) {
	super();
	this.username = username;
	this.password = password;
	URL = uRL;
	this.driverName = driverName;
}
public Driver() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Driver [username=" + username + ", password=" + password + ", URL=" + URL + ", driverName=" + driverName
			+ "]";
}
}
