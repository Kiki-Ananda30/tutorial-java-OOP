package com.tutorial;

public class Main {
    public static void main(String[] args) throws Exception {
        HeroWarrior hero1 = new HeroWarrior("Ucup",100 );

        hero1.display();
        hero1.rush();
        
        // * Upcasting
        Hero regularHero = (Hero) hero1; // ? Dari HeroWarrior ke Hero
        regularHero.display();

        // * Downcasting
        Hero defaultHero = new Hero("Otong", 100);

        defaultHero.display();

        // HeroRanger ranger1 = (HeroRanger) defaultHero; // ? Downcasting dari superclass ke subclass tidak bisa
        // ranger1.display();
        HeroWarrior warrior1 = (HeroWarrior) regularHero; // ? Balik lagi ke Hero, berarti Bisa di downcasting karena bentuk awal sama
        warrior1.display();
        warrior1.rush();
    }
}
