package com.stream.example;

public class Employee {

	private int id;
	private String name;
	private String department;
	private long Salary;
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public long getSalary() {
		return Salary;
	}
	public void setSalary(long salary) {
		Salary = salary;
	}
	public Employee(int id, String name, String department, long salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		Salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", Salary=" + Salary + "]";
	}
	
	
}
