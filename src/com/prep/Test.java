package com.prep;

import java.util.*;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		String input = "java is good technology";
		
		Map<Character, Integer> countChars = new HashMap<>();
		for(int i=0;i<input.length();i++) {
			if(input.charAt(i)!=' ') {
				if(countChars.containsKey(input.charAt(i))) {
					countChars.put(input.charAt(i), countChars.get(input.charAt(i))+1);
				}else {
					countChars.put(input.charAt(i),1);
				}
			}
			
		}
		 Map<Character, Integer> sortedMap = countChars.entrySet().stream().sorted((a,b)->{
			if(a.getValue()==b.getValue()) {
				return a.getKey().compareTo(b.getKey());
			}else {
				return a.getValue().compareTo(b.getValue());
			}
		}).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue, (e1,e2)->e1,LinkedHashMap::new));
				 //.collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));
		 
//		 List<Character> chars = countChars.entrySet().stream().sorted((a,b)->{
//				if(a.getValue()==b.getValue()) {
//					return a.getKey().compareTo(b.getKey());
//				}else {
//					return a.getValue().compareTo(b.getValue());
//				}
//			}).map(a->a.getKey()).collect(Collectors.toList());
		 
//		 chars.stream().forEach(a->System.out.println(a));
//		 System.out.println("4th character is "+ chars.get(3));
		 
		 
		 
		 List<Map.Entry<Character, Integer>> entryList =
			        new ArrayList<>(sortedMap.entrySet());

			Map.Entry<Character, Integer> fourthEntry = entryList.get(3); // index starts from 0
			System.out.println("4th enrty from map "+fourthEntry.getKey() + " : " + fourthEntry.getValue());
		 
	}
	
	

}
