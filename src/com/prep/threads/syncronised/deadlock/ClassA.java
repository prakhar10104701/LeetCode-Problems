package com.prep.threads.syncronised.deadlock;

public class ClassA {
	public synchronized void d1(ClassB b){
		System.out.println("Thread 1 starts execution of d1() method" );
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Thread 1 try's to call B's last()");
		b.last();
	}
	
	public synchronized void last() {
		System.out.println("Inside ClassA this is last method");
	}
}
