package com.prep.leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
	public static void main(String[] args) {
		String str = "pkewwwwwwwwkert";
		int left=0, maxLength=0;
		Set<Character> set = new HashSet<>();
		for(int right=0;right<str.length();right++) {
			char c = str.charAt(right);
			while(set.contains(c)) {
				set.remove(str.charAt(left));
				left++;
			}
			set.add(c);
			maxLength = Math.max(maxLength, right - left + 1);
		}
		System.out.println("substring length without repeating chars "+ maxLength );
		System.out.println("substring length without repeating chars using hash map "+ usingHashMap(str) );
	}
	
	public static int usingHashMap(String s) {
		Map<Character, Integer> map = new HashMap<>();
        int left = 0, maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (map.containsKey(c)) {
                // move left pointer to the next position of last seen char
                left = Math.max(left, map.get(c) + 1);
            }

            map.put(c, right);  // update last seen index
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
	}
}
