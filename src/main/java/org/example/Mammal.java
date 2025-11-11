package org.example;

public class Mammal {
    protected String name;

    public Mammal(String name) {
        this.name = name;
    }

    public void makeSound() {
        System.out.println(name + " издает звук");
    }

    public String getName() {
        return name;
    }
}

