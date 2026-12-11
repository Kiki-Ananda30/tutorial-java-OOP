package com.tutorial;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        Hero defaultHero = new Hero("Dadang", 50);
        WarriorClass hero1 = new WarriorClass("Otong", 100);
        MageClass hero2 = new MageClass("Ucup", 50);

        // defaultHero.display();
        // hero1.display();
        // hero2.display();

        // * Membuat Arraylist
        ArrayList<Hero> heroList = new ArrayList<>();

        // * Memasukkan hero ke ArrayList
        heroList.add(defaultHero);
        heroList.add(hero1);
        heroList.add(hero2);

        // for (int i = 0; i < heroList.size(); i++) {
        // System.out.println("Name = " + heroList.get(i).getName() + " Health = " +
        // heroList.get(i).getHealth());
        // }

        for (Hero hero : heroList) {
            hero.display();
        }

        hero2.setName("Ucok");

        for (Hero hero : heroList) {
            hero.display();
        }
    }
}
