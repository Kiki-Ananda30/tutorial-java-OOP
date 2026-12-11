package com.tutorial;

public class Hero extends Object {
    private String name;

    Hero(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("\nName : " + this.name);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            System.out.println("\nObject reference sama");
            return true;
        } else if (this.getClass() == object.getClass()) {
            System.out.println("\nObject class sama, reference beda");

            Hero heroObject = (Hero) object;
            if (this.name == heroObject.name) {
                System.out.println("Nama sama");
                return true;
            } else {
                System.out.println("Nama berbeda");
                return false;
            }
        } else {
            System.out.println("\nObject reference tidak sama");
            return false;
        }
    }
}
