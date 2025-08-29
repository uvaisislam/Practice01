package com.stream.example;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

	public List<Employee> evluateTaxUsers(){
		 
		List<Employee> employees = new EmployeeDAO().getEmployees();
		
		return employees.stream().filter(obj -> obj.getSalary()>100000).collect(Collectors.toList());
	}
	
	public static void main(String[] args) {
		
		EmployeeService employeeService = new EmployeeService();
		
		System.out.println(employeeService.evluateTaxUsers());
	}
}
