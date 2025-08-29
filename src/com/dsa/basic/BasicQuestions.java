package com.dsa.basic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BasicQuestions {
	
	public static void main(String[] args) {
		//System.out.println("Divisors of 40: " + countDivisors(40));
		//System.out.println("19 is Prime: "+isPrime(19));
		//System.out.println("Square root of 36: " + sqrtPerfectSquareNumber(36));
		System.out.println("6 is perfect number: "+isPerfectNumber(6));
	}
	
	static List<Integer> countDivisors(int number){
		List<Integer> divisors = new ArrayList<Integer>();
		for(int i = 1 ; i <= number ; i++) {
			if(number % i == 0) {
				divisors.add(i);
			}
		}
		Collections.sort(divisors);
		return divisors;
	}
	
	
	// idea is to iterate loop till square root of number as if d is a divisor of n then n/d is also a divisor of n
	static List<Integer> countDivisorsOptimized(int number) {
		List<Integer> divisors = new ArrayList<Integer>();
		for(int i = 1 ; i <= Math.sqrt(number) ; i++) {
			if(number % i == 0) {
				divisors.add(i);
				if(i != number/i) {
					divisors.add(number/i);
				}
			}
		}
		Collections.sort(divisors);
		return divisors;
	}
	
	static boolean isPrime(int n) {
		List<Integer> divisors = countDivisorsOptimized(n);
		return divisors.size() == 2 ? true : false;
	}
	
	static int sqrtPerfectSquareNumber(int n) {
		for(int i = 1 ; i <= Math.sqrt(n) ; i++) {
			if(i * i == n) {
				return i;
			}
		}
		return -1;
	}
	
	static boolean isPerfectNumber(int n) {
		int sum = 0;
		for(int i = 1 ; i <= n/2 ; i++) {
			if(n % i == 0) {
				sum += i;
			}
		}
		return sum == n;
	}

}
