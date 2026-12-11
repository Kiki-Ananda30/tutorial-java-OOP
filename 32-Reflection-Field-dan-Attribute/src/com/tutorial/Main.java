package com.tutorial;

import java.lang.reflect.Field;

import com.hero.Warrior;

public class Main {
    public static void main(String[] args) throws Exception {
        Warrior warrior1 = new Warrior("Otong", 100);
        warrior1.display();
        warrior1.nickname = "Otongman";
        warrior1.display();

        // * Reflection
        Class<?> warrior1Class = warrior1.getClass();
        Class<?> warrior1ParentClass = warrior1.getClass().getSuperclass();
        System.out.println("\nwarrior1 class = " + warrior1Class);
        System.out.println("warrior1 parent class = " + warrior1ParentClass);
        System.out.println("\nwarrior1 class = " + warrior1Class.getName());
        System.out.println("warrior1 parent class = " + warrior1ParentClass.getName());

        // ? Dibawah adalah cara melihat Class Object atau class super/parent paling
        // ?atas.
        Class<?> warrior1SuperSuperClass = warrior1.getClass().getSuperclass().getSuperclass();
        System.out.println("\nwarrior1 class = " + warrior1SuperSuperClass.getName());

        // * Cek attribute dari object warrior1
        System.out.println("\nAttribute dari object warrior1");

        Field[] warrior1Fields = warrior1Class.getFields();
        System.out.println(warrior1Fields[0]);
        // System.out.println(warrior1Fields[1]); // ? Ini error karena hanya bisa
        // ?mengambil field yang visible
        System.out.println(warrior1Fields.length);

        // * Cek attribute semua dari object warrior1
        System.out.println("\nAttribute semua dari object warrior1");

        Field[] warrior1AllFields = warrior1Class.getDeclaredFields();
        System.out.println(warrior1AllFields[0]);
        // System.out.println(warrior1AllFields[1]);
        System.out.println(warrior1AllFields.length);

        System.out.println("foreach loop: ");
        for (Field field : warrior1AllFields) {
            System.out.println(field.getName());
        }

        System.out.println("\nAttribute semua dari superclass Hero");

        Field[] heroAllFields = warrior1ParentClass.getDeclaredFields();
        System.out.println(heroAllFields[0]);
        // System.out.println(warrior1AllFields[1]);
        System.out.println(heroAllFields.length);

        System.out.println("foreach loop: ");
        for (Field field : heroAllFields) {
            System.out.println(field.getName());
        }

        // * Ubah nilai dengan reflection
        System.out.println("\nSebelum: ");
        warrior1.display();

        System.out.println("\nSesudah: ");
        warrior1AllFields[0].set(warrior1, "TongTong");
        warrior1.display();

        warrior1AllFields[1].setAccessible(true);
        warrior1AllFields[1].set(warrior1, "Fighter"); // ! Akan error karena field heroType di class Warrior private.
        // !harus public atau gunakan method .setAccessible(true) agar
        // !bisa di set. Dan pastikan fieldnya tidak final.
        warrior1.display();

        // * Ubah bagian superclass
        heroAllFields[0].setAccessible(true);
        heroAllFields[0].set(warrior1, "Maman");
        heroAllFields[1].setAccessible(true);
        heroAllFields[1].set(warrior1, 0);
        warrior1.display();
    }
}
