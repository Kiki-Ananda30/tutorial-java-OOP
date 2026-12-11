package com.tutorial;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        Hero defaultHero1 = new Hero("John doe", 100);
        Hero defaultHero2 = new Hero("Jane doe", 100);
        Warrior warrior1 = new Warrior("Otong", 100);
        Mage mage1 = new Mage("Wati", 50);

        ArrayList<Hero> heroList = new ArrayList<>();

        // * Menambah dengan .add()
        System.out.println(".add()");
        heroList.add(defaultHero1);
        heroList.add(defaultHero2);
        heroList.add(warrior1);

        System.out.println(heroList);
        System.out.println();

        // * Merubah dengan .set()
        System.out.println(".set()");
        heroList.set(2, mage1);
        System.out.println(heroList);
        System.out.println();

        // * Menghapus dengan .remove()
        System.out.println(".remove()");
        heroList.remove(1);
        System.out.println(heroList);
        System.out.println();

        // * Mengakses dengan .get()
        System.out.println(".get()");
        System.out.println(heroList.get(0));
        System.out.println();

        // * Method-method lainnya
        System.out.println(".size() " + heroList.size());
        System.out.println(".isEmpty() " + heroList.isEmpty());
        System.out.println(".contains() " + heroList.contains(defaultHero1));
        System.out.println(".contains() " + heroList.contains(warrior1));
        System.out.println(".indexOf() " + heroList.indexOf(mage1));
        System.out.println(".indexOf() " + heroList.indexOf(warrior1));
    }
}
