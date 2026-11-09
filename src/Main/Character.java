package Main;

public abstract class Character {
    private String name;
    private int hp;
    private int minDamage;
    private int maxDamage;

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

    public abstract int attack(Character attacker, Character defender);

    public abstract int specialAbility(Character attacker, Character defender, int damage);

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


