package com.codegym.dynamic_binding;

public class App01 {
    
    public static void main(String[] args) {
        // Dynamic binding: JVM's automatic mechanism
        // -> detect method will execute at runtime 
        // when you invoked from object
        Animal miu = new Cat();
        miu.speak();
        
        Animal donan = new Duck();
        donan.speak();
    }
}
