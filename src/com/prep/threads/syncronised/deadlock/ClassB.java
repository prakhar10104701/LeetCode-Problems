package com.prep.threads.syncronised.deadlock;

public class ClassB {
	public synchronized void d2(ClassA a) {
		System.out.println("Thread 2 start execution of d2");
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	public synchronized void last() {
		System.out.println("Inside ClassB this is last()");
	}
}
