package com.Anmol.springCore.sp;

import java.util.List;
import java.util.Map;

public class User {
	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", email=" + email + ", address=" + address + ", phoneno="
				+ phoneno + ", properties=" + properties + "]";
	}
	int id;
	String name;
	String email;
	Address address;
	List<String> phoneno;
	Map<Integer,String> properties;
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public List<String> getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(List<String> phoneno) {
		this.phoneno = phoneno;
	}
	public Map<Integer, String> getProperties() {
		return properties;
	}
	public void setProperties(Map<Integer, String> properties) {
		this.properties = properties;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	

}
