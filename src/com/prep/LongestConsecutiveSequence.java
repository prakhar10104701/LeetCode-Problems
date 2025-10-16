package com.prep;


import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

	public static void main(String[] args) {
		int input [] =  {100, 4, 200, 1, 3, 2};
		//output = streak = 4 - {1,2,3,4} 
		System.out.println("longest streak "+ longestConsecutive(input));
		
	}
	public static int longestConsecutive(int[] nums) {
		int longest=0;
		Set<Integer> set = new HashSet();
		for(int i = 0;i<nums.length;i++) {
			set.add(nums[i]);
		}
		
		for(int num : nums) {
			
			if(!set.contains(num-1)) {
				int currNum = num;
				int streak = 1;
				
				while(set.contains(currNum+1)) {
					currNum++;
					streak++;
				}
				
				longest = Math.max(streak, longest);
			}
		}
		return longest;
	}

}
