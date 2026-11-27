package characters.abilities;

public enum FireAbility {

        ESCAPE_CHANCE(70),
        MAX_CHANCE(100);

        private final int value;

        FireAbility(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }


