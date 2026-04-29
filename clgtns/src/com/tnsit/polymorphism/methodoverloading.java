package com.tnsit.polymorphism;

public class methodoverloading {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		System.out.println(c.add(1,3));
		System.out.println(c.add(4.3,7.5));
		System.out.println(c.add(1,2,3));
		System.out.println(c instanceof Calculator);
	}
}