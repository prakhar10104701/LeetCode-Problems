package com.prep.leetcode;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int arr[] = {7,6,10,5,9,2,1,15,7};
		doMergeSort(arr,0,arr.length-1);
		System.out.println("Sorted array is " + Arrays.toString(arr));

	}

	private static void doMergeSort(int[] arr, int lb, int ub) {
		int mid = (lb + ub)/2;
		if(lb < ub) {
			doMergeSort(arr,lb,mid);
			doMergeSort(arr,mid+1,ub);
			merge(arr,lb,mid,ub);
		}
		
	}

	private static void merge(int[] arr, int lb, int mid, int ub) {
		int i = lb;
		int j = mid+1;
		int k = lb;
		int [] brr = new int [ub+1];
		
		while(i<=mid && j<=ub) {
			if(arr[i] <= arr[j]) {
				brr[k] = arr[i];
				i++;
			}else {
				brr[k] = arr[j];
				j++;
			}
			k++;
		}
		if(i>mid) {
			while(j<=ub) {
				brr[k] = arr[j];
				j++;
				k++;
			}
		}else {
			while(i<=mid) {
				brr[k] = arr[i];
				i++;
				k++;
			}
		}
		
		for (int index = lb; index <= ub; index++) {
	        arr[index] = brr[index];
	    }
		
	}

}
