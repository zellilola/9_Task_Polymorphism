package org.example;

public class Main {

    public static void main(String[] args) {

        Mammal[] mammals = new Mammal[5];


        mammals[0] = new Mammal("Собака");
        mammals[1] = new Cat("Филя");
        mammals[2] = new SmoothHairedCat("Кора");
        mammals[3] = new FoldEaredCat("Бостик");
        mammals[4] = new Cat("Персик");


        for (int i = 0; i < mammals.length; i++) {
            System.out.print((i + 1) + ". ");
            mammals[i].makeSound();
        }

        System.out.println("\n Все животные выполнили общее действие");

    }
}
