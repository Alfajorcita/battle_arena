package Main;

import java.util.Random;

public abstract class Character {
    private String name;
    private int hp;
    private int minDamage;
    private int maxDamage;
    protected Random random;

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

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public int attack(){
        Random random = new Random();
        int damage = random.nextInt(minDamage, maxDamage + 1);
        return damage;
    }

    public abstract void specialAbility();

    public boolean isAlive(){
        return hp > 0;
    }

    public int takeDamage(int damage){
        hp = hp - damage;
        if (hp < 0){
            hp = 0;
        }
        return hp;
    }

}


