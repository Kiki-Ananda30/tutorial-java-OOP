package com.tutorial;

public class HeroTank extends Hero {
    String type = "Tank";

    HeroTank(String nama) {
        super(nama);
    }

    @Override 
    void  display() {
        System.out.println("\nName\t : " + this.nama);
        System.out.println("Class\t : " + this.type);
    }

    void showoff() {
        System.out.println("Saya kuat seperti tank.");
    }
}
