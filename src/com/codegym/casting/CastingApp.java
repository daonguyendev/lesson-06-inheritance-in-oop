package com.codegym.casting;

public class CastingApp {
    
    public static void main(String[] args) {
        // implicit casting:
        // convert from subtype to supertype
        Geometric g = new Circle();

        // explicit casting:
        // convert from supertype to subtype
        Circle c = (Circle) g;
    }
}
