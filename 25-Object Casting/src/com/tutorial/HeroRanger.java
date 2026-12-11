package com.tutorial;

public class HeroRanger extends Hero {
    public String heroClass = "Ranger";

    public HeroRanger(String rangerName, double rangerHealth) {
        super(rangerName, rangerHealth);
    }

    public void display() {
        // System.out.println("Name : " + getName());
        // System.out.println("Health : " + gethealth());
        System.out.println(getName() + " is a " + this.heroClass);
    }
}
