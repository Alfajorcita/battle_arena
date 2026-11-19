package Main;

public class Water extends Character {

    private final static int START_HP = 85;

    public Water(String name, int hp, int minDamage, int maxDamage, SpecialAbility ability) {
        super(name, hp, minDamage, maxDamage, SpecialAbility.HEALING_TIDE);
    }


    @Override
    public void specialAbility() {
        int healAmount = random.nextInt(WaterAbility.HEALING.getMin_Effect(), WaterAbility.HEALING.getMax_Effect() + 1);
        int hp = getHp() + healAmount;

        if (hp > START_HP) {
            hp = START_HP;
        }
        takeDamage(getHp() - hp);

        abilityPrint("and heals " + healAmount + " HP");

    }

}






