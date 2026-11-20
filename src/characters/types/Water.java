package characters.types;

import characters.Character;
import characters.abilities.SpecialAbility;
import characters.abilities.WaterAbility;

public class Water extends Character {

    private final int maxHp;

    public Water(String name, int hp, int minDamage, int maxDamage, SpecialAbility ability) {
        super(name, hp, minDamage, maxDamage, SpecialAbility.HEALING_TIDE);
        this.maxHp = hp;
    }

    @Override
    public void specialAbility() {
        int healAmount = random.nextInt(WaterAbility.HEALING.getMin_Effect(),
                WaterAbility.HEALING.getMax_Effect() + 1);

        if (getHp() + healAmount > maxHp) {
            healAmount = maxHp - getHp();
        }

        int hp = getHp() + healAmount;

        takeDamage(getHp() - hp);
        abilityPrint("and heals " + healAmount + " HP");

    }

}



