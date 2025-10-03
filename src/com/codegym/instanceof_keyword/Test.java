package com.codegym.instanceof_keyword;

public class Test {
    
    public static void main(String[] args) {
        Circle c = new Circle();

        if (c instanceof Circle) {
            System.out.println("The instance of c is Circle");
        } else {
            System.out.println("The instance of c is NOT Circle");
        }
    }
}
