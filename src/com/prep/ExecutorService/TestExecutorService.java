package com.prep.ExecutorService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestExecutorService {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		List<Callable<String>> tasks = new ArrayList<>();
		
		for(int i=1; i<=20; i++) {
			int taskId = i;
			tasks.add(()->{
				Thread.sleep(1000);
				return "Result from Task "+ taskId + " Thread name: "+Thread.currentThread().getName();
			});
		}
		
		List<Future<String>> futures = executor.invokeAll(tasks);
		List<String> results = new ArrayList<>();
		for(Future<String> future : futures) {
			results.add(future.get());
		}
		
		executor.shutdown();
		
		 System.out.println("All task results:");
	        results.forEach(System.out::println);

	}

}
