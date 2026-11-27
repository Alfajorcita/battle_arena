package characters.abilities;

public enum WaterAbility {
    MAX_HEAL(5),
    MIN_HEAL(2);

    private final int value;

    WaterAbility(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

