package com.codegym.interitance_demo;

public class SportCar extends Car {
    private String engine;

    public SportCar(String engine) {
        // super();
        this.engine = engine;
    }

    public SportCar(int id, String name, String color, 
                    int capacity, String engine) {
        super(id, name, color, capacity);
        this.engine = engine;
    }

    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    @Override
    public String toString() {
        return "SportCar [id=" + getId() + ", name=" + getName() + ", color="
                + getColor() + ", capacity=" + getCapacity() + ", engine=" + engine + "]";
    }   
}
