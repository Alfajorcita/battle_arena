package characters.abilities;

public enum ShieldStats {

    DEFAULT_SHIELD(0),
    MIN_DEFEND(5),
    MAX_DEFEND(10);

    private final int value;

    ShieldStats(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
