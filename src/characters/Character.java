package characters;

import characters.abilities.SpecialAbility;
import characters.abilities.SpecialAbilityUser;

import java.util.Random;

public abstract class Character implements SpecialAbilityUser {
    private String name;
    private int hp;
    private int minDamage;
    private int maxDamage;
    private SpecialAbility ability;
    protected Random random;
    private int MIN_HP = 0;

    public Character(String name, int hp, int minDamage,
                     int maxDamage, SpecialAbility ability) {
        this.name = name;
        this.hp = hp;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.ability = ability;
        this.random = new Random();
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public SpecialAbility getAbility() {
        return ability;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int attack() {
        int damage = random.nextInt(minDamage, maxDamage + 1);
        return damage;
    }

    public abstract void specialAbility();

    public boolean isAlive() {
        return hp > MIN_HP;
    }

    public int takeDamage(int damage) {
        hp = hp - damage;
        if (hp < MIN_HP) {
            hp = MIN_HP;
        }
        return hp;
    }

    public void attackPrint(int damage) {
        System.out.println(this.name + " uses attack and does " + damage + " damage");
    }

    public void abilityPrint(String effectDescription) {
        System.out.println(this.name + " uses " + this.ability + " " + effectDescription);

    }

}


