package Main;

public class Water extends Character {

    private final static int START_HP = 85;

    public Water() {
        super("Coral", 85, 5, 16);
    }


    @Override
    public int specialAbility() {
        int healAmount = random.nextInt(Ability.HEALING.getMIN_Effect(), Ability.HEALING.getMAX_Effect() + 1);
        int hp = gethp() + healAmount;

        if (hp > START_HP) {
            hp = START_HP;
        }

        sethp(hp);
        System.out.println(getName() + " uses special ability: Healing Tide and restores her HP with " + healAmount + " HP!");
        System.out.println(getName() + " HP: " + gethp());

        return hp;
    }

}






