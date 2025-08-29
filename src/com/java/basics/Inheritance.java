package com.java.basics;

public class Inheritance {
	public static void main(String[] args) {
		Vehicle car = new Car();
		Vehicle bike = new Bike();
		car.start();
		bike.start();
		
		Car car1 = new Car();
		Bike bike1 = new Bike();
		car1.start();
		car1.drive();
		bike1.start();
		bike1.ride();
	}
}

class Vehicle{
	void start() {
		System.out.println("Vehicle is starting...");
	}
}

class Car extends Vehicle{
	void drive() {
		System.out.println("Car is driving");
	}
	
	void start() {
		System.out.println("Car is starting...");
	}
}

class Bike extends Vehicle{
	void ride() {
		System.out.println("Bike is riding");
	}
	
	void start() {
		System.out.println("Bike is starting...");
	}
}
