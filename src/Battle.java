public class Battle {


    int damage = attacker.attack();

    defender.takeDamage(damage);

    System.out.println(attacker.getName() + " attacks "
        + defender.getName() + " with " + damage + " damage.");
}
