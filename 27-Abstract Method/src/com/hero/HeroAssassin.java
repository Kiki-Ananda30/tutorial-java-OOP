package com.hero;

public class HeroAssassin extends Hero {
    public HeroAssassin(String name) {
        super(name);
    }

    public void levelUp() {
        this.setLevel();
    }
}
