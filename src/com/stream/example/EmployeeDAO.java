package com.stream.example;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
	
	public List<Employee> getEmployees(){
		
		List<Employee> employees = new ArrayList<Employee>();
		
		employees.add(new Employee(100, "Mohit", "HR", 100000));
		employees.add(new Employee(105, "Rohit", "IT", 200000));
		employees.add(new Employee(110, "Akshay", "Finance", 1000000));
		employees.add(new Employee(120, "Arun", "Management", 900000));
		
		return employees;
	}

}
