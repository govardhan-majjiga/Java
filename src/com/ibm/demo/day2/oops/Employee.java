package com.ibm.demo.day2.oops;

public class Employee {
	int id;
	String name;
	double salary;
	
	public Employee() {
		System.out.println("Default Construstor");
	}


	public Employee(int id, String name) {
		System.out.println("parameter Constructor");
		this.id = id;
		this.name = name;
		
	}
	
	public Employee(int id, String name, double salary) {
		System.out.println("3 args of constr");
		this.id = id;
		this.name = name;
		this.salary = salary;
	}


	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
	

}
