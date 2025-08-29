package com.lambda.demo;

interface Calculator {

	// void switchOn();
	// int sum(int i, int j);
	int subtraction(int i, int j);
	
}

public class CalculatorDemo {

	public static void main(String[] args) {

		/*
		 * Calculator calculator = () -> System.out.println("Switch On");
		 * 
		 * calculator.switchOn();
		 */

		/*
		 * Calculator calculator = (i, j) -> (i+j) ;
		 * 
		 * System.out.println(calculator.sum(1, 2));
		 */
		
		Calculator calculator = (i, j) -> {
			if(i<j)
				return j-i;
			else
				return i-j;
		};
		
		System.out.println(calculator.subtraction(5, 6));

	}

}
