
public class Fire extends Character {

    public Fire() {
        super("Pyro", 100, 5, 15);
    }

    private boolean fireEscapeActive = false;

    @Override
    public void specialAbility() {
        fireEscapeActive = true;
        System.out.println(getName() + " uses "
                + SpecialAbility.FIRE_ESCAPE);
    }

    //@Override
    //public int specialAbility() {
        //int damage = attack() * 3;
        //System.out.println(getName() + " unleashes a Fireball!");
        //return damage;
        //}


}


