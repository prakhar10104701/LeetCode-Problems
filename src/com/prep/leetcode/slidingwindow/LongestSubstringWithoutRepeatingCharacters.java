package com.prep.leetcode.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {
	
	public static void main(String[] args) {
		String str = "pkewwwwwwwwkert";
		System.out.println(findLongestSubstringWithoutRepeatingChars(str));
	}

	private static int findLongestSubstringWithoutRepeatingChars(String str) {
		// TODO Auto-generated method stub
		int i =0; 
		int j=0;
		int maxLen = 0;
		Map<Character, Integer> map = new HashMap<>();
		while (j < str.length()) {
			char ch = str.charAt(j);
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
			if(map.size() == j-i+1) {
				maxLen = Math.max(maxLen, j-i+1);
			}
			while(map.get(ch) > 1) {
				Character c = str.charAt(i);
				map.put(c, map.get(c)-1);
				
				if(map.get(c) == 0) {
					map.remove(c);
				}
				i++;
			}
			
			j++;
		}
		
		
		return maxLen;
	}
}
