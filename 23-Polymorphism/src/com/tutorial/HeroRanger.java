package com.tutorial;

public class HeroRanger extends Hero {
    String type = "Ranger";

    HeroRanger(String nama) {
        super(nama);
    }

    @Override 
    void  display() {
        System.out.println("\nName\t : " + this.nama);
        System.out.println("Class\t : " + this.type);
    }
}
