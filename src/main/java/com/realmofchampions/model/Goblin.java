package com.realmofchampions.model;

public class Goblin extends Character {
    
    public Goblin(String name) {
        super(name, 120, 12); // 120 Max HP, 12 Base Attack
    }

    @Override
    public int attack() {
        System.out.println(this.name + " stabs with a rusty dagger!");
        return this.baseAttackPower;
    }
}
