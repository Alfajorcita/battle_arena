
public class Pyro extends Character {

    public Pyro() {
        super("Pyro", 100, 5, 15);
    }

    @Override
    public int SpecialAbility() {
        return 0;
    }

    @Override
    public int specialAbility() {
        int damage = attack() * 3;
        System.out.println(getName() + " uses special ability!");
        return damage;
        }


}


