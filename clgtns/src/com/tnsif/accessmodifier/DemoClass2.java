package com.tnsif.accessmodifier;

public class DemoClass2 {
	int a = 9;
	private String s = "Vishal";
	private void display() {
		System.out.println("Welcome");
	}
	public static void main(String[] args) {
		DemoClass2 p = new DemoClass2();
		System.out.println(p.a);
		System.out.println(p.s);
	p.display();
	}

}
