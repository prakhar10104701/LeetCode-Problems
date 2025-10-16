package com.prep;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TopKElements {
	
	public static void main(String[] args) {
		int nums[] = {1,1,1,2,2,3};
		int k=2;
		
		 List<Integer> topK = Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream().sorted((e1,e2)->e2.getValue().compareTo(e1.getValue())).limit(k)
		.map(e1->e1.getKey()).collect(Collectors.toList());
	 
		 Integer[] arr = topK.toArray(new Integer[0]);
	    
	}
	
	
	
	
}	
