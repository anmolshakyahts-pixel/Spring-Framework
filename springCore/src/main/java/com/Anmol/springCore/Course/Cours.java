package com.Anmol.springCore.Course;

public class Cours {
	String name;
	int duration;
	double price;
	Faculty faculty;
	@Override
	public String toString() {
		return "Cours [name=" + name + ", duration=" + duration + ", price=" + price + ", faculty=" + faculty + "]";
	}
	public Faculty getFaculty() {
		return faculty;
	}
	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	

}
