package com.tutorial;

public class Main {
    public static void main(String[] args) throws Exception {
        Hero hero1 = new Hero("Mimin", 10);
        hero1.display();

        HeroRanger hero2 = new HeroRanger("Bujang", 8);
        hero2.display();

        HeroRanger hero3 = new HeroRanger("Dudung");
        hero3.display();
    }
}
