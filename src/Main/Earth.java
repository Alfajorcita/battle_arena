package Main;

public class Earth extends Character {

    private int shield = ShieldStats.DEFAULT_SHIELD.getValue();

    public Earth(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
    }

    @Override
    public void specialAbility() {
        int min = ShieldStats.MIN_DEFEND.getValue();
        int max = ShieldStats.MAX_DEFEND.getValue();

        int defend = random.nextInt(min, max + 1);
        this.shield = this.shield + defend;

        System.out.println(getName() + " use " + SpecialAbility.EARTH_ABSORB + " and block up to " + defend + " damage at the next attack!");
    }

    @Override
    public int takeDamage(int damage){
        int actualDamage = damage - shield;
        if (actualDamage < ShieldStats.DEFAULT_SHIELD.getValue()) {
            actualDamage = ShieldStats.DEFAULT_SHIELD.getValue();
        }
        shield = 0;

        System.out.println(getName() + " takes " + actualDamage + " damage!" );

        return super.takeDamage(actualDamage);
    }

}

