package org.example;

public class FoldEaredCat extends Cat {

    public FoldEaredCat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (вислоухая кошка) мяукает громко: МЯУ-МЯУ!");
    }
}
