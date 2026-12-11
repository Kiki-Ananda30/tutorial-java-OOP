package com.tutorial;

public class Hero {
    private String name;
    private double health;

    Hero(String heroName, double heroHealth) {
        this.name = heroName;
        this.health = heroHealth;
    }

    // * Getter
    public String getName() {
        return this.name;
    }

    public double gethealth() {
        return this.health;
    }

    // * Setter
    public void setName(String newName) {
        this.name = newName;
    }

    public void setHealth(double newHealth) {
        this.health = newHealth;
    }

    public void display() {
        System.out.println(this.name + " is a default or regular Hero");
    }
}
