package com.codegym.overloading_technique;

// overloading technique:
// - in 1 class have mutiple methods with the same name, 
// but different about:
//   + number of parameters
//   + type of parameters
//   + return type of methods
public class Calculator {
    
    public int sum(int a, int b) {
        return a + b;
    }

    public double sum(int a, int b, double c) {
        return a + b + c;
    }
}
