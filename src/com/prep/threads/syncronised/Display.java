package com.prep.threads.syncronised;

public class Display {
	public synchronized void displayN() {
		for(int i=1; i<=10;i++) {
			System.out.println("print "+ i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public synchronized void displayC() {
		for(int i=65; i<=75;i++) {
			System.out.println("print "+(char) i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
