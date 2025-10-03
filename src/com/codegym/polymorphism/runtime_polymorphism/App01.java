package com.codegym.polymorphism.runtime_polymorphism;

public class App01 {
    
    public static void main(String[] args) {
        // Runtime polymorphism
        Cat miu = new Cat();
        miu.speak();
        
        Duck donan = new Duck();
        donan.speak();
    }
}
