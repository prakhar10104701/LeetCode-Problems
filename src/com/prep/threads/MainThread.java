package com.prep.threads;

public class MainThread {

	public static void main(String[] args) {
		MyThread t = new MyThread();
		t.start();
		t.interrupt();
		System.out.println("End of main Thread");

	}

}
