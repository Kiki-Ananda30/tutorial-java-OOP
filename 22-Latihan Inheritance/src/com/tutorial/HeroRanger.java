package com.tutorial;

public class HeroRanger extends Hero {
    String type = "Ranger";

    // * Subclass constructor
    HeroRanger(String rangerName, double rangerPowerAttack, double rangerHealth) {
        super(rangerName, rangerPowerAttack, rangerHealth);
    }

    @Override 
    void display() {
        super.display();
        System.out.println("Class : " + this.type);
    }

    @Override 
    void damageTaken(double damage) {
        System.out.println(this.name + " Received half damage " + damage + " --> " + 0.5 * damage);
        this.health -= 0.5 * damage;
    }
}
