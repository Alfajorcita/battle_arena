package Main;

public abstract class Character {
    private static String name;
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

    public abstract int attack();

    public abstract void specialAbility();

    public boolean isAlave(){
        if (hp <0){
            return false;
        }
        return true;
    }



}


