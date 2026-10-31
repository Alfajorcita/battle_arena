package Main;

import java.util.Random;

public abstract class Character {

    private String name;
    private int HP;
    private int minDamage;
    private int maxDamage;
    private final static Random random = new Random();


    public Character(String name, int HP, int minDamage, int maxDamage) {
        this.name = name;
        this.HP = HP;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return HP;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public void setMinDamage(int minDamage) {
        this.minDamage = minDamage;
    }

    public void setMaxDamage(int maxDamage) {
        this.maxDamage = maxDamage;
    }

    public int attack() {
        int damage = random.nextInt(getMinDamage(), getMaxDamage() + 1);

        System.out.println(getName() + " attacks with " + damage + " damage");

        return damage;
    }

        public boolean isAlive() { //Kontrollera om karaktären fortfarande lever
            if (getHP() > 0) {
                return true;
            }

            System.out.println(getName() + " is defeated");
            return false;
        }

    public abstract int specialAbility();
}



//aktiveras när ett vilkor uppfyllt. vi funderar lite på

//}