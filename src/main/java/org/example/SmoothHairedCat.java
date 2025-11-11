package org.example;

public class SmoothHairedCat extends Cat {

    public SmoothHairedCat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (гладкошерстная кошка) мяукает тихо: Мяу...мяу...");
    }
}