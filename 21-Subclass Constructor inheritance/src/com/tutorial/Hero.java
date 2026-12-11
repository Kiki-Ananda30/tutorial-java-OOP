package com.tutorial;

class Hero {
    String name;
    double defence;

    Hero(String heroName, double heroDefence) {
        this.name = heroName;
        this.defence = heroDefence;
    }

    Hero(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Hero name : " + this.name);
        System.out.println("Hero defence : " + this.defence + "\n");
    }
}
