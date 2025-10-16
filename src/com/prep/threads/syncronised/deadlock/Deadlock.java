package com.prep.threads.syncronised.deadlock;

public class Deadlock extends Thread{
	ClassA a = new ClassA();
	ClassB b = new ClassB();
	
	public void m1() {
		this.start();
		a.d1(b);
	}
	
	public void run() {
		b.d2(a);
	}
	
	public static void main(String[] args) {
		Deadlock d = new Deadlock();
		d.m1();
	}
	
}
