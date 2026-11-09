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

    public int getHp() {
        return hp;
    }

    public void sethp(int hp) {
        this.hp = hp;
    }


    public int attack() {
        int damage = random.nextInt(minDamage,maxDamage + 1);
        return damage;
    }

    public boolean isAlive() { //Kontrollera om karaktären fortfarande lever
            return hp > 0;
        }

    public int takeDamage(int damage) {
        hp = hp - damage;

        if (hp < 0) {
            hp = 0;
        }
        return hp;
    }

    public abstract int specialAbility();

}
