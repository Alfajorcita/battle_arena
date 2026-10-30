package Main;

public class Earth extends Character {
    public Earth() {
        super("Terra Stonebreaker", 90, 10, 15);
    }

    @Override
    public int attack() {

        int damage = getMinDamage() + (int)(Math.random() * ((getMaxDamage() - getMinDamage()) + 1));

        System.out.println(getName() + " använder Rock Bash och gör " + damage + " damage.");
        return damage;

        /*
        target = choice;
        result = targetCurrentHp - damage;

        System.out.println(target + " har " + result + " HP kvar.");
        */

    }

    @Override
    public void specialAbility() {

    }
}


/*
specialability name: Avalanche Strike
defense name: Geo-Shell
*/
