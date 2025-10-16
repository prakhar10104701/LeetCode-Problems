package com.prep.leetcode;

import java.util.regex.Pattern;

public class RegexMatching {

	public static void main(String[] args) {
		String s = "";
		String p = "";
		System.out.println(isMatch(s,p));
		
	}
	
	public static boolean isMatch(String s, String p) {
        Pattern pattern =Pattern.compile(p);
        Matcher matcher = pattern.matcher(s);
        return matcher.find();
    }

}
