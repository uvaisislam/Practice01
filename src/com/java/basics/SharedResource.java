package com.java.basics;

public class SharedResource {
	
	public int value;
	public boolean isProduced = false;
	
	public synchronized void produce(int data) throws InterruptedException {
		while(isProduced) {
			wait();
		}
		value = data;
		isProduced = true;
		System.out.println("Produced: "+value);
		notify();
	}
	
	public synchronized void consume() throws InterruptedException {
		while(!isProduced) {
			wait();
		}
		isProduced = false;
		System.out.println("Consumed: "+value);
		notify();
	}
	
	
	public static void main(String[] args) {
		SharedResource resource = new SharedResource();
		
		Thread producer = new Thread(() -> {
			try {
				for(int i = 0 ; i < 5 ; i++) {
					resource.produce(i);
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		
		Thread consumer = new Thread(() -> {
			try {
				for(int i = 0 ; i < 5 ; i++) {
					resource.consume();
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		
		producer.start();
		consumer.start();
	}
	
}