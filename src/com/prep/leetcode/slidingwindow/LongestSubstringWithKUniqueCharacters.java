package com.prep.leetcode.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstringWithKUniqueCharacters {
	
	public static void main(String[] args) {
		String str = "aabacbebebe";
		int k =3;
		System.out.println(findLengthOfLongestSubArrayWithUniqueCharacters(str,k));
	}

	private static int findLengthOfLongestSubArrayWithUniqueCharacters(String str, int k) {
		int i =0;
		int j =0;
		int maxSize = 0;
		//Set<Character> set = new HashSet<>(); 
		Map<Character, Integer> map = new HashMap<>();
		while(j < str.length()) {
			Character ch = str.charAt(j);
			map.put(str.charAt(j), map.getOrDefault(ch, 0)+1);
				
			
			if(map.size() == k) {
				maxSize = Math.max(maxSize, j-i+1);
				
			}
			while(map.size() > k ) {
				Character c = str.charAt(i);
				map.put(c, map.get(c)-1);
				
				if(map.get(c) == 0) {
					map.remove(c);
				}
				
				
				i++;
			}
			j++;
		}
		
		return maxSize;
	}
}
