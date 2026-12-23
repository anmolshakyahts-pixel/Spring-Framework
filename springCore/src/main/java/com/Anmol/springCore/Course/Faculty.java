package com.Anmol.springCore.Course;

public class Faculty {
String name;
String Expertise;
double Salary;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getExpertise() {
	return Expertise;
}
public void setExpertise(String expertise) {
	Expertise = expertise;
}
public double getSalary() {
	return Salary;
}
public void setSalary(double salary) {
	Salary = salary;
}
@Override
public String toString() {
	return "Faculty [name=" + name + ", Expertise=" + Expertise + ", Salary=" + Salary + "]";
}

}
