package com.prep.leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CombinationOfLetters {
	private static final Map<Character, String> phoneMap = new HashMap<>();
    static {
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");
    }
	
	
	public static void main(String[] args) {
		System.out.println(findCombination("23"));
	}
	private static List<String> findCombination(String digits) {
		if (digits == null || digits.isEmpty()) {
            return new ArrayList<>();
        }
		List<String> result = new ArrayList<>();
        result.add(""); // start with an empty string
        
        for (char digit : digits.toCharArray()) {
        	String letters = phoneMap.get(digit);
        	List<String> next = new ArrayList<>();
            
        	for (String combination : result) {
                for (char c : letters.toCharArray()) {
                    next.add(combination + c);
                }
                
            }
        	result = next;
        }
		return result;
		
	}
		
	
}
