package com.Anmol.springCore.sp;

public class Address {
	String city;
	int houseno;
	String state;
	@Override
	public String toString() {
		return "Address [city=" + city + ", houseno=" + houseno + ", state=" + state + ", getCity()=" + getCity()
				+ ", getHouseno()=" + getHouseno() + ", getState()=" + getState() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getHouseno() {
		return houseno;
	}
	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}

}
