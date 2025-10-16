package com.prep.leetcode;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {
		int [] inputArr = {2,7,11,15};
		int target = 9;
		
		Map<Integer,Integer> map = new HashMap<>();
		int [] outputArr = new int [inputArr.length];
		for(int i=0; i<inputArr.length;i++) {
			int diff = target - inputArr[i]; 
			if(map.containsKey(diff)) {
			
				System.out.println(inputArr[i]+" "+inputArr[map.get(diff)]);
				outputArr[0] = map.get(diff);
				outputArr[1] = i;
			}else {
				map.put(inputArr[i], i);
			}
		}
	}

}
