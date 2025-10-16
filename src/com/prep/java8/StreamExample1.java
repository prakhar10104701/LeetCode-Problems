package com.prep.java8;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamExample1 {
	
	public static void main(String[] args) {
		String str = "Java is a very good language";
		
		
		Map<Character, Long> charCountMap = str.chars()
        .mapToObj(c -> (char) c)
        .filter(c -> c != ' ') // Ignore spaces
        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		
		str.chars().
		mapToObj(c->(char)c)
		.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		
		Map<Character, Long> map = str.chars()
				.mapToObj(c -> (char) c)
				.filter(c -> c != ' ' )
				.collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
		
		char firstRepeatingChar = map.entrySet().stream()
				.filter(e1 -> e1.getValue()>1)
				.map(e ->e.getKey())
				.findFirst()
				.get();
		System.out.println(firstRepeatingChar);
	
		
	}
}
