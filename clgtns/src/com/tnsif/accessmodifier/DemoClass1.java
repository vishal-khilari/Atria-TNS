package com.tnsif.accessmodifier;

public class DemoClass1 {
	int a = 9;
	public String s = "Vishal";
	public void display() {
		System.out.println("Welcome");
	}
	public static void main(String[] args) {
		DemoClass1 p = new DemoClass1();
		System.out.println(p.a);
		System.out.println(p.s);
	p.display();
	}

}
