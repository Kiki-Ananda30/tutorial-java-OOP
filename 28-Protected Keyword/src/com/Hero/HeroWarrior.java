package com.Hero;

public class HeroWarrior extends Hero {
    public HeroWarrior(String warriorName) {
        super(warriorName);
    }

    public void display() {
        System.out.println(this.getName());
    }

    public void setName(String newName) {
        super.setName(newName);
    }
}
