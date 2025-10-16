package com.prep.leetcode;

public class DivideTwoIntegers {
	public static void main(String[] args) {
		System.out.println(divide(10,3));
	}
	
	public static int divide(int dividend, int divisor) {
	       int absDividend = Math.abs(dividend);
	       int absDivisor = Math.abs(divisor);
	       int sum = 0;
	       int count = 1;
	       if(absDividend == absDivisor){
	        return divisor < 0 || dividend <0 ? -1:1;
	       }
	        while(sum <=absDividend){
	            sum = sum+absDivisor;
	            count++;
	        }

	        return  divisor < 0 || dividend <0 ? -count:count;
	    }
}
