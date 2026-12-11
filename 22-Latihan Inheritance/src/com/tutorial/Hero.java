package com.tutorial;

class Hero {
    String name;
    double powerAttack, health;

    Hero(String heroName, double heroPowerAttack, double heroHealth) {
        this.name = heroName;
        this.powerAttack = heroPowerAttack;
        this.health = heroHealth;
    }

    void display() {
            System.out.println("\nName : " + this.name);
            System.out.println("Health : " + this.health);
            System.out.println("Attack power : " + this.powerAttack);
        }

    void attack(Hero opponent) {
        System.out.println("\n" + this.name + " is attacking " + opponent.name);
        opponent.damageTaken(powerAttack);
        System.out.println("health : " + opponent.health);
    }

    void damageTaken(double damage) {
        System.out.println(this.name + " Received damage " + damage);
        this.health -= damage;
    }
}
