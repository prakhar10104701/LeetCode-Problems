package com.prep.leetcode;

import java.util.Arrays;

public class QuickSort {

	public static void main(String[] args) {
		int arr[] = {7,6,10,5,9,2,1,15,7};
		doQuickSort(arr,0,arr.length-1);
		System.out.println("Sorted array is " + Arrays.toString(arr));
	}

	private static void doQuickSort(int[] arr, int i, int length) {
		int lb = i;
		int ub = length;
		if(lb < ub) {
			int loc = partition(arr,lb,ub);
			doQuickSort(arr,lb,loc-1);
			doQuickSort(arr,loc+1,ub);
		}
		
		
	}

	private static int partition(int[] arr, int lb, int ub) {
		int start = lb;
		int end = ub;
		int pivot = arr[lb];
		
		while(start<end) {
			while(start <= ub && arr[start] <= pivot) {
				start++;
			}
			while(arr[end] > pivot) {
				end --;
			}
			if(start<end) {
				swap(arr, start, end);
			}
		}
		swap(arr, lb,end);
		
		return end;
	}
	
	private static void swap(int[] arr, int i, int j) {
	    int temp = arr[i];
	    arr[i] = arr[j];
	    arr[j] = temp;
	}
	
	

}
