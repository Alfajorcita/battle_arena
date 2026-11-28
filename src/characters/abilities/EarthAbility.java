package characters.abilities;

public enum EarthAbility {

    DEFAULT_SHIELD(0),
    MIN_DEFEND(5),
    MAX_DEFEND(10);

    private final int value;

    EarthAbility(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
