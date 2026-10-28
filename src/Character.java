public abstract class Character {
    private String name;
    private int hp;
    private int baseAttack;
    private int baseDefense;

    public Character(String name, int hp, int baseAttack, int baseDefense) {
        this.name = name;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public int getBaseDefense() {
        return baseDefense;
    }




}
