public enum special{
    HYDROSTRIKE ("Hydro strike", 12);

    private final String attackDescription;
    private final int specialDamage; // Inkapsling

    special(String attackDescription, int specialDamage) {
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
