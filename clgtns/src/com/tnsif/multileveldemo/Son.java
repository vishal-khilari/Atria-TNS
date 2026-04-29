package com.tnsif.multileveldemo;


public class Son extends Father {
	String cycle="pink";
	void read() {
		System.out.println("Java");
		
	}
	public static void main(String[] args) {
		Son c = new Son();
		System.out.println(c.money);
		System.out.println(c.car);
		System.out.println(c.cycle);
		c.drink();

	}

}