package com.hero;

public class Warrior extends Hero {
    public String nickname;
    private String heroType = "Warrior";

    public Warrior(String name, double health) {
        super(name, health);
    }

    @Override
    public void display() {
        System.out.print("Nama saya " + getName() + ", darah saya " + getHealth() + ". Saya adalah " + this.heroType);
        if (this.nickname == null) {
            System.out.println(". Saya tidak punya nama panggilan.");
        } else {
            System.out.println(". Nama panggilan saya " + this.nickname + ".");
        }
    }
}
