package com.tutorial;

public class HeroRanger extends Hero {
    String type = "Ranger";

    HeroRanger(String rangerName, double rangerHealth) {
        super(rangerName, rangerHealth);
    }

    @Override 
    public void display() {
        System.out.println("\nName : " + this.name);
        System.out.printf("Health : %.0f\n", getHealth());
        System.out.println("Class : " + this.type);
    }
}
