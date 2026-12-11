package com.tutorial;

public class Main {
    public static void main(String[] args) throws Exception {
        Hero defaultHero = new Hero("Ucup");
        defaultHero.display();

        // * Class Object sebagai Superclass
        Object hero1 = defaultHero;
        // hero1.display(); // ! Object hero1 tidak memiliki method display()
        System.out.println(hero1.toString()); // ! Akan error jika object bernilai null (NullPointerException), karena
                                              // ! mencoba memanggil metode pada referensi kosong.
        System.out.println(defaultHero.toString()); // ! Akan error jika object bernilai null (NullPointerException),
                                                    // ! karena mencoba memanggil metode pada referensi kosong.

        System.out.println(hero1); // ? tidak error jika object bernilai null
        System.out.println(defaultHero); // ? tidak error jika object bernilai null

        // * object.equals()
        System.out.println(defaultHero.equals(hero1));

        Hero hero2 = new Hero("Otong");
        Hero hero3 = new Hero("Otong");
        Hero hero4 = new Hero("Otong");
        Hero hero5 = new Hero("Maman");

        Jagoan siJago = new Jagoan("Si Otong");

        System.out.println(hero2.equals(hero3));
        System.out.println(hero2.equals(hero1));
        System.out.println(hero4.equals(siJago));
        System.out.println(hero4.equals(hero5));

        // * Override equals() di class Hero
    }
}
