package characters.types;

import characters.Character;
import characters.abilities.SpecialAbility;
import characters.abilities.FireAbility;

public class Fire extends Character {

    private boolean fireEscapeActive = false;

    public Fire(String name, int hp, int minDamage,
                int maxDamage, SpecialAbility ability) {

        super(name, hp, minDamage, maxDamage,
                SpecialAbility.FIRE_ESCAPE);
    }

    @Override
    public void specialAbility() {
        fireEscapeActive = true;
        abilityPrint("to escape next attack");
    }

    @Override
    public int takeDamage(int damage) {

        if (fireEscapeActive) {
            fireEscapeActive = false;

            int chance = random.nextInt(
                    FireAbility.MAX_CHANCE.getValue());

            if (chance < FireAbility.ESCAPE_CHANCE.getValue()) {
                System.out.println(getName() + " escapes the attack!");
                return getHp();
            }
        }

        return super.takeDamage(damage);
    }
}


