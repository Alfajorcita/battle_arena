package Main;

public class Earth extends Character {
    public Earth(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
    }

// Earth-character: Terra Stonebreaker, 90 HP, Attack (Rock Bash) 10-15 damage, Defend (Earth Absorb) 5-10 HP

    @Override
    public int attack(Character attacker, Character defender) {

        int damage = getMinDamage() + (int)(Math.random() * ((getMaxDamage() - getMinDamage()) + 1));

        defender.takeDamage(damage);

        System.out.println(attacker.getName() + " använder Rock Bash på "+ defender.getName() + " och gör " + damage + " damage.");
        return damage;


    }
    @Override
    public int specialAbility(Character attacker, Character defender, int incomingDamage) {

        int defend = 5 + (int)(Math.random() * ((10 - 5) + 1));

        int finalDamage = incomingDamage - defend;

        if (finalDamage < 0) {
            finalDamage = 0;
        }

        attacker.takeDamage(finalDamage);

        System.out.println(attacker.getName() + " använder Earth Absorb och blockerar " + defender.getName() + "s " + defend + " skada. " + attacker.getName() + " tar " + finalDamage + " i skada.");

        return finalDamage;

    } //
}

