
public class Pyro extends Character {

    public Pyro() {
        super("Pyro", 100, 5, 15);
    }

    @Override
    public int attack() {
        int damage = random.nextInt(getMinDamage(), getMaxDamage() + 1);
        System.out.println(getName() + " attacks with " + damage + " damage");
        return damage;
    }

    public boolean isAlive() {
        if (getHp() > 0) {
            return true;
        }
        return false;
    }
}

