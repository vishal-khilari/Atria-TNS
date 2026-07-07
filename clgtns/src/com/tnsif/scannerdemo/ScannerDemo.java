package com.tnsif.scannerdemo;

import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name:");
        String name = sc.next();

        System.out.println("Name is: " + name);

        sc.close();
    }
}