package Main;

import java.util.Random;

public class Fire extends Character {

    public Fire(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
        this.fireEscapeActive = fireEscapeActive;
    }

    private boolean fireEscapeActive = false;
    private final Random random = new Random();

    @Override
    public void specialAbility() {
        fireEscapeActive = true;
        System.out.println(getName() + " uses "
                + SpecialAbility.FIRE_ESCAPE);
    }

    @Override
    public int takeDamage(int damage) {

        if (fireEscapeActive) {
            fireEscapeActive = false;

            int chance = random.nextInt(100);

            if (chance < 70) {
                System.out.println(getName() + " escapes the attack!");
                return getHp();
            }

            System.out.println(getName() + " fails to escape!");
        }

        return super.takeDamage(damage);
    }

}


    //@Override
    //public int specialAbility() {
        //int damage = attack() * 3;
        //System.out.println(getName() + " unleashes a Fireball!");
        //return damage;
        //}





