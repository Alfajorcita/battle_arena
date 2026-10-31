package Main;

public enum Ability {
    HYDROSTRIKE ("Hydro strike", 12);

    private final String attackDescription;
    private final int specialDamage; // Inkapsling

    Ability(String attackDescription, int specialDamage) {
        this.attackDescription = attackDescription;
        this.specialDamage = specialDamage;
    }

    public int getSpecialDamage() {
        return specialDamage;
    }

    public String attackDescription() {
        return attackDescription;
    }
}
