package com.tutorial;

import com.hero.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // * Membuat object dari class non-abstract
        HeroWarrior hero1 = new HeroWarrior("Otong");
        // System.out.println(hero1.getName());
        hero1.display();
        hero1.setLevel();
        hero1.display();

        HeroMage hero3 = new HeroMage("Dadang");
        // System.out.println(hero3.getName());
        hero3.display();
        hero3.setLevel();
        hero3.display();
        hero3.setLevel();
        hero3.display();

        HeroAssassin hero4 = new HeroAssassin("Maman");
        hero4.display();
        hero4.levelUp();
        hero4.display();

        // * Membuat object dari class abstract
        // Hero hero2 = new Hero("Mario"); // ! Akan error
        // System.out.println(hero2.getName());

    }
}
