package com.prep;

import java.util.ArrayList;
import java.util.ArrayList;
import java.util.List;

public class Interview1 {

	public static void main(String[] args) {
		List<Integer> list= new ArrayList<>();
		list.add(5);
		list.add(10);
		list.add(2);
		list.add(8);
		list.add(15);
		list.add(6);
		
		list.stream().max((a,b)->b.compareTo(a)).get();
		System.out.println("2nd max is'"+ list.stream().sorted((a,b)->b.compareTo(a)).skip(1).findFirst().get());
		
		int max=Integer.MIN_VALUE;
		int secMax=Integer.MIN_VALUE;
		for (int num : list) {
            if (num > max) {
            	secMax = max;
                max = num;
            } else if (num > secMax && num < max) {
            	secMax = num;
            }
        }
		
		System.out.println(secMax);
		
	}

}
