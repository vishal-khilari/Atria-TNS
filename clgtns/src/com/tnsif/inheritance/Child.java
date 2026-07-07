package com.tnsif.inheritance;

// Single Level Inheritance
public class Child extends Parent {

    String cycle = "Pink";

    void read() {
        System.out.println("Child is reading Java.");
    }

    public static void main(String[] args) {
        Child c = new Child();

        // Inherited properties from Parent
        System.out.println("Money: " + c.money);
        System.out.println("Car: " + c.car);

        // Child's own property
        System.out.println("Cycle: " + c.cycle);

        // Inherited method
        c.drink();

        // Child's own method
        c.read();
    }
}