package com.codegym.interitance_demo;

public class Car {
    private int id;
    private String name;
    private String color;
    private int capacity;
    
    public Car() {
    }

    public Car(int id, String name, String color, int capacity) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.capacity = capacity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Car [id=" + id + ", name=" + name + ", color=" + color + ", capacity=" + capacity + "]";
    }
}
