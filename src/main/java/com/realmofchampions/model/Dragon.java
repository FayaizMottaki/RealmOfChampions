package com.realmofchampions.model;

import com.realmofchampions.interfaces.Attackable;
import com.realmofchampions.interfaces.SpecialAbility;

public class Dragon extends Character implements SpecialAbility {
    private int cooldown = 0;

    public Dragon(String name) {
        super(name, 300, 18); // Higher HP and attack than Orc
    }

    @Override
    public int attack() {
        if (cooldown > 0) cooldown--;
        System.out.println(this.name + " slashes with razor-sharp claws!");
        return this.baseAttackPower;
    }

    @Override
    public void useSpecialAbility(Attackable target) {
        if (!canUseSpecialAbility()) return;
        System.out.println(this.name + " unleashes INFERNO BREATH!");
        target.takeDamage(this.baseAttackPower + 14);
        cooldown = 3;
    }

    @Override
    public boolean canUseSpecialAbility() {
        return cooldown == 0;
    }
}