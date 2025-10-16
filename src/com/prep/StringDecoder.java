package com.prep;

import java.util.Stack;

public class StringDecoder {

	public static void main(String[] args) {
		String s = "2[N]5[AB]";
		System.out.println("Decoded string is "+ generateDecodedString(s));

	}

	private static String generateDecodedString(String s) {
		Stack<StringBuilder> stringStack = new Stack<>();
		Stack<Integer> countStack = new Stack<>();
		int k = 0;
		StringBuilder current = new StringBuilder();
		for(Character c: s.toCharArray()) {
			if(Character.isDigit(c)){
				k = k*10 + c - '0';
			}else if(c == '['){
				countStack.push(k);
				stringStack.push(current);
				k=0;
				current = new StringBuilder();
			}else if(c == ']') {
				StringBuilder decoded = stringStack.pop();
				int repeatTimes = countStack.pop();
				for(int i = 0; i< repeatTimes;i++) {
					decoded.append(current);
				}
				current = decoded;
			}else {
				current.append(c);
			}
		}
		return current.toString();
	}

}
