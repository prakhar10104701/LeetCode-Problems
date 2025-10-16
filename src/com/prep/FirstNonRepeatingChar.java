package com.prep;

import java.util.Map;
import java.util.Stack;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
	public static void main(String[] args) {
		
		String brackets = "{()}{{[[]";
		
		System.out.println("String is balanced : "+ checkBalanceString(brackets));
		
		
	}
	
	public static boolean checkBalanceString(String brackets) {
		Stack<Character> stack = new Stack<>();
		
		for(int i = 0; i<brackets.length();i++ ) {
			if(brackets.charAt(i)=='(' || brackets.charAt(i) =='{'||brackets.charAt(i)=='[') {
				stack.add(brackets.charAt(i));
			}
			else {
				stack.pop();
			}
		}
		
		if(stack.isEmpty()) {
			return true;
		}
		
		return false;
	}
		
//		
//		String s = "pprkakhahr";
//		int n =2;
//		Map<Character, Long> map = s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())); 
//		
//		int count = 0;
//		for(int i=0; i< s.length();i++) {
//			if(map.containsKey(s.charAt(i)) && map.get(s.charAt(i))==1){
//				count++;
//			}
//			
//			if(count == n) {
//				System.out.println("nth non repeating character is "+ s.charAt(i));
//				break;
//			}
//			
//		}
//		
//		System.out.println("There are nth non repeating characters");
	
}
