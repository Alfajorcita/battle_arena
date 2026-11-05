package Main;

import java.util.Random;

public abstract class Character {

    private String name;
    private int hp;
    private int minDamage;
    private int maxDamage;


    Random random = new Random();


    public Character(String name, int hp, int minDamage, int maxDamage) {
        this.name = name;
        this.hp = hp;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
    }

    public String getName() {
        return name;
    }

    public int gethp() {
        return hp;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public void sethp(int hp) {
        this.hp = hp;
    }


    public int attack() {
        int damage = random.nextInt(getMinDamage(), getMaxDamage() + 1);
        System.out.println(getName() + " attacks with " + damage + " damage");
        return damage;
    }

        public boolean isAlive() { //Kontrollera om karaktären fortfarande lever
            return gethp() > 0;
        }

    public int takeDamage(int damage) {
        hp = hp - damage;

        if (hp < 0) {
            hp = 0;
        }
        return hp;
    }

/*
    public void takeDamage(int damage){
        sethp() = gethp() - damage;
        if (gethp() < BattleService.MIN_HP){
            sethp(); = BattleService.MIN_HP;
        }

 */
    public abstract int specialAbility();



}




//aktiveras när ett vilkor uppfyllt. vi funderar lite på

//}