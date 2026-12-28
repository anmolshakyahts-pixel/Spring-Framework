package entits;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Employee {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
long id;
String name;
double salary;
public long getId() {
	return id;
}
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}
public Employee(long id, String name, double salary) {
	super();
	this.id = id;
	this.name = name;
	this.salary = salary;
}
public void setId(long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}

}
