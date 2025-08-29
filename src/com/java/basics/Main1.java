package com.java.basics;

import java.util.Scanner;

public class Main1 {
	
	public static void main(String[] args) {
	
		int i;
		for(i = 0 ; i<5 ; i++) {
			System.out.println(i);
		}
		System.out.println(i);
		Scanner scanner = new Scanner(System.in);
		int day;
		System.out.println("Enter a number between 1-7");
		day = scanner.nextInt();
		
		switch(day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
		default:
			System.out.println("Invalid number");
		}
		
		
		scanner.close();
	}
	

}
