package com.tutorial;

public class Hero {
    private String name;
    private double health;

    Hero(String heroName, double heroHealth) {
        this.name = heroName;
        this.health = heroHealth;
    }

    // * getter
    String getName() {
        return this.name;
    }

    double getHealth() {
        return this.health;
    }

    // * setter
    void setName(String newName) {
        this.name = newName;
    }

    void display() {
        System.out.println("\nHero name : " + getName());
        System.out.println("Hero health : " + getHealth());
    }
}
