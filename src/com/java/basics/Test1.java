package com.java.basics;

public class Test1 {
	public static int sum = 0;
	public static int factorial = 1;
	public static void main(String[] args) {
		System.out.println(factorial(15));
	}
	
	static void print(int i, int n) {
		if(i > n) {
			return;
		}
		System.out.println("Uvais");
		i++;
		print(i, n);
	}
	
	public static int findSum(int i, int n) {
        // code here
		if(i == 1) {
			sum = 0;
		}
        if(i > n){
            return sum;
        }
        sum  += i;
        i++;
        return findSum(i, n);
    }
	
	public static int factorial(int n) {
		if(n == 1) {
			return factorial;
		}
		factorial *= n;
		n--;
		return factorial(n);
	}

}
