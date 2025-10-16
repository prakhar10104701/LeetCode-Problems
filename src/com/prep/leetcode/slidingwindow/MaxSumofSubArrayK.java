package com.prep.leetcode.slidingwindow;

public class MaxSumofSubArrayK {
	
	public static void main(String[] args) {
		int arr[] = {7,6,10,5,9,2,1,15,7};
		int k =3;
		System.out.println(findMaxSumInSubArr(arr,k));
	}

	private static int findMaxSumInSubArr(int[] arr, int k) {
		int sum = 0; 
		int maxSum = 0;
		// i and j taken to maintain window
		// i+j-1  is the size of window
		int i =0;
		int j =0;
		
		while(j<arr.length) {
			if(j-i+1 < k) {
				sum = sum + arr[j];
				j++;
			}else if(j-i+ 1 ==k) {
				sum = sum + arr[j];
				maxSum = Math.max(maxSum, sum);
				sum = sum - arr[i];
				i++;
				j++;
			}
		}
		
		
		return maxSum;
	}
}
