package com.tnsif.exception;

public class Stringindexofbound {
	public static void main(String[] args) {
		String str = "Atria clg";
		try {
			char ch = str.charAt(20);
			
		}
		catch(StringIndexOutOfBoundsException r) {
			System.out.println(r);
		}
		System.out.println("Exception caught");

		
	}

}
