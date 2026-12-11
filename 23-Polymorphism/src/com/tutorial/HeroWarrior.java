package com.tutorial;

public class HeroWarrior extends Hero {
    String type = "Warrior";

    HeroWarrior(String nama) {
        super(nama);
    }

    @Override 
    void  display() {
        System.out.println("\nName\t : " + this.nama);
        System.out.println("Class\t : " + this.type);
    }
}
