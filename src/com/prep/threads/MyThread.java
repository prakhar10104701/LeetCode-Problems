package com.prep.threads;

public class MyThread extends Thread{
	public void run() {
		for(int i=1; i <=10 ; i++) {
			
			try {
				System.out.println("I am Lazy Thread "+i);
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.println("I got interrupted");
			}
		}
	}
}
