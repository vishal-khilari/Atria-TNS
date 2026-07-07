package com.tnsif.scannerdemo;

import java.util.Scanner;

public class mainmethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the person name:");
        String name = sc.next();

        System.out.println("Enter the income:");
        int income = sc.nextInt();

        Person p = new Person();
        p.setName(name);
        p.setIncome(income);

        TaxCalculation t = new TaxCalculation();
        t.calculateTax(p);

        System.out.println(p);

        sc.close();
    }
}