package com.hero;

public class HeroWarrior extends Hero {
    public HeroWarrior(String warriorName) {
        super(warriorName);
    }

    public void levelUp() {
        this.setLevel();
    }
}
