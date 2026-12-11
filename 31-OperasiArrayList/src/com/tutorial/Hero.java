package com.tutorial;

public class Hero {
    private String name;
    private double health;

    Hero(String name, double health) {
        this.name = name;
        this.health = health;
    }

    // * Setter
    void setName(String name) {
        this.name = name;
    }

    void setHealth(double health) {
        this.health = health;
    }

    // * Getter
    String getName() {
        return this.name;
    }

    double getHealth() {
        return this.health;
    }

    // ---
    void display() {
        System.out.println("Nama saya " + this.name + ", darah saya " + this.health + "%%");
    }

    @Override
    public String toString() {
        return "Hero " + this.name;
    }
}
