package com.tutorial;

public class Hero {
    public String name;
    private double health;

    Hero(String heroName, double heroHealth) {
        this.name = heroName;
        this.health = heroHealth;
    }

    public double getHealth() {
        // System.out.println("Health : " + this.health);
        return this.health;
    }

    final void setHealth(double newHealth) {
         this.health = newHealth;
    }

    final void setHealth(String mode) { // ? final method bisa di overload
         if (mode.equals("reset")) {
            this.health = 10;
         }
    }

    public void display() {
        System.out.println("\nName : " + this.name);
        System.out.printf("Health : %.0f\n", getHealth());
    }
}
