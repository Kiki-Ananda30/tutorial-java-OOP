package com.hero;

public abstract class Hero {
    private String name;
    private double health;

    Hero() {
        this.name = "John doe";
        this.health = 10;
    }

    Hero(String name, double health) {
        this.name = name;
        this.health = health;
    }

    // * Getter
    public String getName() {
        return this.name;
    }

    public double getHealth() {
        return this.health;
    }

    public void display() {
        System.out.println("Nama saya " + this.name + ", darah saya " + this.health);
    }
}
