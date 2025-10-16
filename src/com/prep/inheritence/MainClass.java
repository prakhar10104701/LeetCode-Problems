package com.prep.inheritence;

public class MainClass {

	public static void main(String[] args) {
		Child c = new Child();	
		c.m1();
		c.m2();
		
		Parent p =new Parent();
		p.m1();
		
		Parent p1 = new Child();
		p1.m1();
		
		
	}

}

