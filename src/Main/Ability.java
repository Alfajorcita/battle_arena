package Main;

public enum Ability {
    HEALING ("Healing tide", 7,4);

    private final String abilityName;
    private final int MAX_Effect;
    private final int MIN_Effect;

    // Inkapsling


    Ability(String abilityName, int MAX_Effect, int MIN_Effect) {
        this.abilityName = abilityName;
        this.MAX_Effect = MAX_Effect;
        this.MIN_Effect = MIN_Effect;
    }

    public String getAbilityName() {
        return abilityName;
    }

    public int getMAX_Effect() {
        return MAX_Effect;
    }

    public int getMIN_Effect() {
        return MIN_Effect;
    }
}
