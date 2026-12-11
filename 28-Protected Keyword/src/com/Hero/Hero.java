package com.Hero;

public abstract class Hero {
    protected String name;
    int level;

    public Hero(String heroName) {
        this.name = heroName;
        level = 1;
    }

    public abstract void display();

    protected String getName() {
        String str = "Name : " + this.name + " Lvl- " + this.level;
        return str;
    }

    protected void setName(String newName) {
        this.name = newName;
    }
}
