package com.codegym.interitance_demo;

public class CarManagement {
    
    public static void main(String[] args) {
        // SportCar f1 = new SportCar(1, "F1", "Red", 2, "V8");
        // System.out.println(f1);

        SportCar f2 = new SportCar("V9");
        System.out.println(f2);

        f2.setName("F2");
        System.out.println(f2);
    }
}
