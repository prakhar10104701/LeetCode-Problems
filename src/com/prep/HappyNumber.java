package com.prep;

public class HappyNumber {
	public static void main(String[] args) {
		int n = 1111111;
//		Explanation:
//			1*1 + 9*9 = 82
//			8*8 + 2*2 = 68
//			6*6 + 8*8 = 100
//			1*1 + 0*0 + 0*0 = 1
		System.out.println(isNumberHappy(n));
	}

	private static boolean isNumberHappy(int n) {
		int sqSum = 0;
		while(n>0) {
			int remainder = n%10;
			sqSum = sqSum +  remainder*remainder;
			n = n/10;
		}
		
		while(sqSum/10 != 0) {
			return isNumberHappy(sqSum);
		}
		if(sqSum == 1) {
			return true;
		}
		return false;
	}
}
