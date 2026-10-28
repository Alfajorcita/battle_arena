public class Water extends Character {

    public Water() {
        super("Coral", 85, 13, 9);
    }


    @Override
    public void specialAttack(Character target) {
        int damage = special.HYDROSTRIKE.getSpecialDamage();

        System.out.println(getName() + " uses "
                + special.HYDROSTRIKE.attackDescription() + "!");

        target.setHealth(target.getHealth() - damage);

        System.out.println(target.getName() + " loses "
                + damage + " HP!");
    }

    @Override
    public void heal() {
        if (getHealth() < 85) {
            setHealth(getHealth() + getHealingSelf());

            System.out.println(getName() + " heals itself with "
                    + getHealingSelf() + " HP!");

            if (getHealth() >= 85) {
                setHealth(85);
            }
        }

    }

}


