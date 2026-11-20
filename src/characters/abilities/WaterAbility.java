package characters.abilities;

public enum WaterAbility {
    HEALING (18,24);

    private final int Max_Effect;
    private final int Min_Effect;

    WaterAbility(int Max_Effect, int Min_Effect) {
        this.Max_Effect = Max_Effect;
        this.Min_Effect = Min_Effect;
    }

    public int getMax_Effect() {
        return Max_Effect;
    }

    public int getMin_Effect() {
        return Min_Effect;
    }
}
