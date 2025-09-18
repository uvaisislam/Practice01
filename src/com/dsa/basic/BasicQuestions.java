package com.dsa.basic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BasicQuestions {
	
	public static void main(String[] args) {
		//System.out.println("Divisors of 40: " + countDivisors(40));
		//System.out.println("19 is Prime: "+isPrime(19));
		//System.out.println("Square root of 36: " + sqrtPerfectSquareNumber(36));
		//System.out.println("6 is perfect number: "+isPerfectNumber(6));
		int[] fibSeries = fibonacciNumbers(10);
		for(int fib : fibSeries) {
			//System.out.println(fib);
		}
		//System.out.println(reverseDigits(198));
	}
	
	
	// count number of divisors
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
	
	//check prime number
	static boolean isPrime(int n) {
		List<Integer> divisors = countDivisorsOptimized(n);
		return divisors.size() == 2 ? true : false;
	}
	
	
	//square of perfect square number
	static int sqrtPerfectSquareNumber(int n) {
		for(int i = 1 ; i <= Math.sqrt(n) ; i++) {
			if(i * i == n) {
				return i;
			}
		}
		return -1;
	}
	
	//perfect number
	static boolean isPerfectNumber(int n) {
		int sum = 0;
		for(int i = 1 ; i <= n/2 ; i++) {
			if(n % i == 0) {
				sum += i;
			}
		}
		return sum == n;
	}
	
	
	//Fibonacci numbers
	public static int[] fibonacciNumbers(int n) {
        int arr[] = new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = fibonacciNumber(i);
        }
        return arr;
    }
    
    public static int fibonacciNumber(int n){
        if(n <= 1){
            return n;
        }
        return fibonacciNumber(n-1) + fibonacciNumber(n-2);
    }
    
    
    //gcd of two numbers
    public static int gcd(int a, int b) {
        // code here
        while(a > 0 && b > 0){
            if(a > b){
                a = a % b;
            } else{
                b = b % a;
            }
        }
        
        if(a == 0){
            return b;
        }
        
        return a;
    }
    
    //reverse digits of a number
    public static int reverseDigits(int n) {
        // Code here
        int revNumber = 0;
        while(n > 0){
            int lastDigit = n % 10;
            revNumber = revNumber * 10 + lastDigit;
            n = n/10;
        }
        return revNumber;
    }
    
    //print 1 to n without loop
    public static void print(int i, int n){
        if(i > n){
            return;
        }
        System.out.print(i + " ");
        i++;
        print(i, n);
    }
    
    
	// check if number is Armstrong number or not (An Armstrong number of three
	// digits is a number such that the sum of the cubes of its digits is equal to
	// the number itself. 371 is an Armstrong number since 3^3 + 7^3 + 1^3 = 371)
    static boolean armstrongNumber(int n) {
        // code here
        int originalNumber = n;
        int k = extractNumberOfDigits(n);
        int sum = 0;
        while(n > 0){
            int lastDigit = n % 10;
            sum += Math.pow(lastDigit, k);
            n = n/10;
        }
        return (sum == originalNumber);
    }
    
    static int extractNumberOfDigits(int n){
        int count = 0;
        while(n > 0){
            n = n/10;
            count++;
        }
        return count;
    }
    

    //print n to 1 without using loops
    static void printNos(int N) {
        // code here
        if(N >= 1){
            System.out.print(N+" ");
            N = N-1;
            printNos(N);
        } else{
            return;
        }
        
    }

}
