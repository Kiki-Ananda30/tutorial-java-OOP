package com.tutorial;

public class Main {
    public static void main(String[] args) throws Exception {
        // visibility
        // 1. Public: Jika method atau attribute dalam public secara explisit, 
        //    maka subclass tidak boleh mengurangi visibility
        // 2. Private: Jika method atau attribute dalam private secara explisit,
        //    maka subclass pun tidak dapat mengakses
        // 3. Final: method atau attribute dengan final keyword akan diwariskan,
        //    tetapi tidak bisa dioverride. dalam class yang sama bisa dioverload

        Hero defaultHero = new Hero("John Doe", 100);
        HeroWarrior hero1 = new HeroWarrior("Shepard", 100);
        HeroRanger hero2 = new HeroRanger("Garrus", 85);

        defaultHero.display();
        hero1.display();
        hero2.display();
        
        hero1.setHealth(120);
        hero1.display();
        hero2.setHealth(90);
        hero2.display();
        
        defaultHero.setHealth("reset");
        defaultHero.display();
    }
}
