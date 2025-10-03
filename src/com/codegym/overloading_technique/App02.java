package com.codegym.overloading_technique;

public class App02 {
    
    public static void main(String[] args) {
        Calculator c1 = new Calculator();

        // Compile time polymorphism
        int total01 = c1.sum(1, 1);
        double total02 = c1.sum(1, 2, 3.0);

        System.out.println(total01);
        System.out.println(total02);
    }
}
