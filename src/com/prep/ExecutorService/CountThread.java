package com.prep.ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class CountThread implements ThreadFactory{

	private final AtomicInteger threadCount = new AtomicInteger(0);
	
	public static void main(String[] args) throws InterruptedException {
		CountThread factory = new CountThread();
        ExecutorService executor = Executors.newFixedThreadPool(3, factory);
        for (int i = 0; i < 5; i++) {
        	executor.submit(
        			()->{
        				System.out.println(Thread.currentThread().getName()+" is executing task");
        				
        				try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
        			}
        	);
        }
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Total threads created: " + factory.getThreadCount());

	}

	@Override
	public Thread newThread(Runnable r) {
		int count = threadCount.incrementAndGet();
		System.out.println("Creating thread # "+count);
		
		return new Thread(r,"Custom Thread "+count);
	}
	
	 public int getThreadCount() {
	        return threadCount.get();
	    }

}
