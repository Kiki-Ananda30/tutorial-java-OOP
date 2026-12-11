package com.hero;

public class HeroMage extends Hero {
    public HeroMage(String mageName) {
        super(mageName);
    }

    public void levelUp() {
        this.setLevel();
    }
}
