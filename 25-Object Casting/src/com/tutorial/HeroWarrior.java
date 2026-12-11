package com.tutorial;

public class HeroWarrior extends Hero{
    public String heroClass = "Warrior";

    public HeroWarrior(String warriorName, double warriorHealth) {
        super(warriorName, warriorHealth);
    }

    public void display() {
        // System.out.println("Name : " + getName());
        // System.out.println("Health : " + gethealth());
        System.out.println(getName() + " is a " + this.heroClass);
    }

    public void rush() {
        System.out.println("Rush attack");
    }
}
