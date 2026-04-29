package com.tnsif.superkeyword;

public class PushNotifications extends notification {
	String message = "push notification";
	
	void dis(){
		System.out.println("Child "+message);
		System.out.println("Parent "+super.message);
	}
	public static void main(String[] args) {
		PushNotifications p = new PushNotifications();
		p.dis();

	}

}