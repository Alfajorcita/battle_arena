package Main;

public enum Health {
    WATER (85, 0),
    FIRE (90, 0),
    EARTH(97, 0);

    private final int MAX_HP;
    private final int MIN_HP;

    Health(int MAX_HP, int MIN_HP) {
        this.MAX_HP = MAX_HP;
        this.MIN_HP = MIN_HP;
    }
    public int getMaxHP() {
        return MAX_HP;
    }
    public int getMinHP() {
        return MIN_HP;
    }

}
