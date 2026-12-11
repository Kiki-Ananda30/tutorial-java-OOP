package com.tutorial;

public class Main {
    public static void main(String[] args) throws Exception {
        Hero hero1 = new Hero("Otong", 25, 80);
        hero1.display();

        HeroRanger hero2 = new HeroRanger("Ucup", 18, 60);
        hero2.display();

        hero1.attack(hero2);
        hero2.display();
        
        hero2.attack(hero1);
        hero1.display();
    }
}
