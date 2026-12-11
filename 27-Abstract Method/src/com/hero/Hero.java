package com.hero;

public abstract class Hero {
    private String name;
    private int level;

    public Hero(String heroName) {
        this.name = heroName;
        this.level = 1;
    }

    public void display() {
        System.out.println("\nName : " + this.name);
        System.out.println("Level : " + this.level);
    }

    public String getName() {
        return this.name;
    }

    public void setLevel() {
        this.level++;
    }

    // * abstract method
    public abstract void levelUp();
}
