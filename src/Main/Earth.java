package Main;

public class Earth extends Character {

    private int shield = ShieldStats.DEFAULT_SHIELD.getValue();

    public Earth(String name, int hp, int minDamage, int maxDamage, SpecialAbility ability) {
        super(name, hp, minDamage, maxDamage, SpecialAbility.EARTH_ABSORB);
    }

    @Override
    public void specialAbility() {
        int min = ShieldStats.MIN_DEFEND.getValue();
        int max = ShieldStats.MAX_DEFEND.getValue();

        int defend = random.nextInt(min, max + 1);
        this.shield = defend;  // ändrad så att ny sköld ersätter den gamla, så det inte går att lägga flera sköldar på hög ifall spelaren väljer detta varje omgång

        abilityPrint("to block " + defend + " damage at next attack");
    }

    @Override
    public int takeDamage(int damage){
        int actualDamage = damage - shield;
        if (actualDamage < ShieldStats.DEFAULT_SHIELD.getValue()) {
            actualDamage = ShieldStats.DEFAULT_SHIELD.getValue();
        }
        shield = 0;
        return super.takeDamage(actualDamage);
    }
}

