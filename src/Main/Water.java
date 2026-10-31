package Main;

public class Water extends Character {

    public Water() {
        super("Coral", 85, 6, 16);
    }

    @Override
    public int specialAbility() {
        if (getHP() <= 20) {
            int damage = Ability.HYDROSTRIKE.getSpecialDamage();

            System.out.println(getName() + " uses "
                    + Ability.HYDROSTRIKE.attackDescription()
                    + " and does " + damage + " damage!");

            return damage;
        } else {
            System.out.println("You need 20 HP or less to use Hydrostrike!");
            return 0;
        }
    }
}






