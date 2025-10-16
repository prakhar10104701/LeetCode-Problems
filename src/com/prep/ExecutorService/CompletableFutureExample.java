package com.prep.ExecutorService;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		CompletableFuture<String> future = CompletableFuture.supplyAsync(()->{
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return "Hello from Completable Future" + Thread.currentThread().getName();
		});
		
		System.out.println("Doing some other work");
		
		String result = future.get();
		System.out.println("result from future" + result);
		
	}

}
