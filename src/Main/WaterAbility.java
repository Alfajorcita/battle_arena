package Main;

public enum WaterAbility {
    HEALING ("Healing tide", 5,2);

    private final String abilityName;
    private final int Max_Effect;
    private final int Min_Effect;

    // Inkapsling


    WaterAbility(String abilityName, int Max_Effect, int Min_Effect) {
        this.abilityName = abilityName;
        this.Max_Effect = Max_Effect;
        this.Min_Effect = Min_Effect;
    }

    public String getAbilityName() {
        return abilityName;
    }

    public int getMax_Effect() {
        return Max_Effect;
    }

    public int getMin_Effect() {
        return Min_Effect;
    }
}
