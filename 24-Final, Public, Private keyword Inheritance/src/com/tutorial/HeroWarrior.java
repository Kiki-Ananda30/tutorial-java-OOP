package com.tutorial;

public class HeroWarrior extends Hero {
    String type = "Warrior";

    HeroWarrior(String heroName, double heroHealth) {
        super(heroName, heroHealth);
    }

    @Override 
    public void display() {
        System.out.println("\nName : " + this.name);
        System.out.printf("Health : %.0f\n", getHealth());
        System.out.println("Class : " + this.type);
    }
}
