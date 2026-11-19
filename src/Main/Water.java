package Main;

public class Water extends Character {

    private final int maxHp;

    public Water(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
        this.maxHp = hp;
    }

    @Override
    public void specialAbility() {
        int healAmount = random.nextInt(WaterAbility.HEALING.getMin_Effect(), WaterAbility.HEALING.getMax_Effect() + 1);

        if (getHp() + healAmount > maxHp) {
            healAmount = maxHp - getHp();
        }

        int hp = getHp() + healAmount;

        takeDamage(getHp() - hp);
        System.out.println(getName() + " uses special ability and restores her HP with " + healAmount + " HP!");
        System.out.println(getName() + " current HP: " + getHp());

    }

}


/*
healAmount är hur många HP Coral ska få tillbaka. Först slumpas ett värde mellan minEffect och maxEffect.
If-satsen kollar om Coral går över sitt max-HP. getHp() hämtar hur mycket HP hon har just nu.
 Om hon har 60 HP, max är 65 och hon slumpar fram 10, skulle hon hamna på 70. Då ändras healAmount till 5,
 eftersom det bara saknas 5 HP.

int hp = getHp() + healAmount; räknar ut vad Corals HP ska bli efter läkningen.
Här blir det 60 + 5 = 65. Hon har fortfarande 60 HP i spelet tills nästa rad körs.

takeDamage(getHp() - hp); ändrar hennes HP i spelet. Skillnaden blir 60 - 65 = -5.
takeDamage() drar av -5, vilket är samma sak som att lägga till 5. Då har Coral 65 HP.
Alltså negativ skada ger hp tillbaka.
 */



