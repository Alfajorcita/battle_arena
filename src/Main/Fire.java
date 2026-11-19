package Main;

import java.util.Random;

public class Fire extends Character {

    public Fire(String name, int hp, int minDamage, int maxDamage, SpecialAbility ability) {
        super(name, hp, minDamage, maxDamage, SpecialAbility.FIRE_ESCAPE);
    }

    private boolean fireEscapeActive = false;

    @Override
    public void specialAbility() {
        fireEscapeActive = true;
        abilityPrint("to escape next attack");
    }

    @Override
    public int takeDamage(int damage) {

        if (fireEscapeActive) {
            fireEscapeActive = false;

            int chance = random.nextInt(100);

            if (chance < 70) {
                System.out.println(getName() + " escaped the attack");
                return getHp();
            }

            // fail escape: syns i "Current HP i slutet av omgången"
        }

        return super.takeDamage(damage);
    }

}






