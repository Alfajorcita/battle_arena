package characters.types;

import characters.Character;
import characters.abilities.EarthAbility;
import characters.abilities.SpecialAbility;

public class Earth extends Character {

    private int shield = EarthAbility.DEFAULT_SHIELD.getValue();

    public Earth(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage, SpecialAbility.EARTH_ABSORB);
    }

    @Override
    public void specialAbility() {
        int min = EarthAbility.MIN_DEFEND.getValue();
        int max = EarthAbility.MAX_DEFEND.getValue();

        int defend = random.nextInt(min, max + 1);
        this.shield = defend;

        abilityPrint("to block " + defend + " damage at next attack");
    }

    @Override
    public int takeDamage(int damage) {
        int actualDamage = damage - shield;
        if (actualDamage < EarthAbility.DEFAULT_SHIELD.getValue()) {
            actualDamage = EarthAbility.DEFAULT_SHIELD.getValue();
        }
        shield = 0;
        return super.takeDamage(actualDamage);
    }
}

