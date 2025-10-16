package com.prep;

public class SumOfDigitsInNumber {
	
	public static void main(String[] args) {
		int n = 445374;
		System.out.println(findSumOfDigits(n));
		
	}

	private static int findSumOfDigits(int n) {
		
		int sum = 0;
		
		
		while (n>0) {
			int remainder = n%10;
			sum = sum + remainder;
			n = n/10;
		}
		while(sum/10 != 0) {
		 	return findSumOfDigits(sum);
		}
		
		return sum;
	}
	
	
}
