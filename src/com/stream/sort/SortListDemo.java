package com.stream.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.stream.example.Employee;
import com.stream.example.EmployeeDAO;

public class SortListDemo {
	
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<Integer>();
		
		list.add(20);
		list.add(10);
		list.add(17);
		list.add(23);
		list.add(35);
		
		System.out.println(list.stream().sorted().collect(Collectors.toList()));  //ascending order
		
		System.out.println(list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));  //descending order
		
		List<Employee> employees = new EmployeeDAO().getEmployees();
		
		Collections.sort(employees, new MyComparator());
		
		System.out.println(employees);
		
		
	}

}

class MyComparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		return (int) (o1.getSalary() - o2.getSalary());
	}
	
}
