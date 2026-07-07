package com.tnsif.scannerdemo;

public class TaxCalculation {
    public void calculateTax(Person p) {
        if (p.getIncome() < 15000) {
            p.setTax(0);
        } 
        else if (p.getIncome() >= 15000 && p.getIncome() <= 30000) {
            p.setTax((int)(p.getIncome() * 0.10));
        } 
        else {
            p.setTax((int)(p.getIncome() * 0.20));
        }
    }
}