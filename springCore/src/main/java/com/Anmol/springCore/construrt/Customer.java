package com.Anmol.springCore.construrt;

public class Customer {
	int custromer;
	String name;
	String phoneno;
	public Customer(int custromer, String name, String phoneno) {
		super();
		this.custromer = custromer;
		this.name = name;
		this.phoneno = phoneno;
	}
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Customer [custromer=" + custromer + ", name=" + name + ", phoneno=" + phoneno + "]";
	}

}
