package com.hero;

public abstract class Hero {
    private String name;

    public Hero(String heroName) {
        this.name = heroName;
    }

    public String getName() {
        return this.name;
    }
}
