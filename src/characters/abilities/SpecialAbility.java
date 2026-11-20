package characters.abilities;

public enum SpecialAbility {

        FIRE_ESCAPE("Fire Escape"),
        HEALING_TIDE("Healing Tide"),
        EARTH_ABSORB("Earth Absorb");

    private final String text;

    SpecialAbility (String text){
            this.text = text;
    }

    @Override
    public String toString(){
            return this.text;
    }

    }

