package com.prep.leetcode.slidingwindow;

public class LongestSubArrayofSumK {

	public static void main(String[] args) {
		
		int arr [] = {4,1,1,1,2,3,5};
		int k = 5;
		System.out.println(findMaxSizeOfSubArray(arr,k));

	}

	private static int findMaxSizeOfSubArray(int[] arr, int k) {
		// TODO Auto-generated method stub
		int i = 0;
		int j = 0;
		int sum = 0;
		int maxSize = 0;
		int size = 0;
		while(j<arr.length) {
			sum = sum + arr[j];
			
			if(sum == k) {
				size = j-i+1;
				maxSize = Math.max(maxSize, size);
				
			}
			
			while(sum > k && i <= j) {
				sum = sum - arr[i];
				i++;
			}
			j++;
				
			
		}
		
		return maxSize;
	}

}
