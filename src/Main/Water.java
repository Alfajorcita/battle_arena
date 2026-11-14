package Main;

public class Water extends Character {

    private final static int START_HP = 85;

    public Water(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
    }


    @Override
    public void specialAbility() {
        int healAmount = random.nextInt(WaterAbility.HEALING.getMin_Effect(), WaterAbility.HEALING.getMax_Effect() + 1);
        int hp = getHp() + healAmount;

        if (hp > START_HP) {
            hp = START_HP;
        }
        takeDamage(getHp() - hp);
        System.out.println(getName() + " uses special ability: Healing Tide and restores her HP with " + healAmount + " HP!");
        System.out.println(getName() + " current HP: " + hp);

    }

}






