package com.tutorial;

public class Main {
    public static void main(String[] args) throws Exception {
        Hero heroDefault = new Hero("Default Hero");
        heroDefault.display();

        HeroWarrior hero1 = new HeroWarrior("Otong");
        hero1.display();

        // * Polymorphic
        HeroTank hero2 = new HeroTank("Maman");
        hero2.display();
        hero2.showoff();
        
        // HeroRanger hero3 = new Hero(); // ! Akan error
        // hero3.display();
        
        Hero hero3 = new HeroRanger("Mahmood");
        hero3.display();

        // * Arraylist
        Hero[] heroes = new Hero[4];
        heroes[0] = heroDefault;
        heroes[1] = hero1;
        heroes[2] = hero2;
        heroes[3] = hero3;

        heroes[0].display();
        heroes[1].display();
        heroes[2].display();
        heroes[3].display();

        // heroes[2].showoff(); // ! Akan error karena heroes type-nya Hero sedangkan heroes[2] type-nya HeroTank

        hero1.attack(hero3);
    }
}
