package com.tutorial;

import com.hero.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // * Membuat object dari class non-abstract
        HeroWarrior hero1 = new HeroWarrior("Otong");
        System.out.println(hero1.getName());

        HeroMage hero3 = new HeroMage("Dadang");
        System.out.println(hero3.getName());

        // * Membuat object dari class abstract
        // Hero hero2 = new Hero("Mario"); // ! Akan error
        // System.out.println(hero2.getName());
    }
}
