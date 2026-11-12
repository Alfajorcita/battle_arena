package Main;

import java.util.Random;

public class Earth extends Character {

    private int shield = 0;

    public Earth(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
    }

   @Override
    public void specialAbility() {

       Random random = new Random();
       int defend = random.nextInt(6) + 5; // 5 - 10 damage
       this.shield = this.shield + defend;

       System.out.println(getName() + " use Earth Absorb and block up to " + defend + " damage at the next attack!");
    }

    @Override
    public int takeDamage(int damage){
        int actualDamage = damage - shield;
        if (actualDamage < 0){
            actualDamage = 0;
        }
        shield = 0;

        System.out.println(getName() + " use Rock Bash and deals " + actualDamage + " damage!" );

        return super.takeDamage(actualDamage);
    }

    /*
    Earth använder specialAbility() för att ladda skölden och @Override på takeDamage() för att absorbera nästa träff.

    Attack (shield == 0): Om Earth inte har använt sin specialförmåga är shield alltid 0.
    När Earth då tar skada räknar metoden ut damage - 0, vilket gör att karaktären tar helt vanlig skada.

    specialAbility: När spelaren väljer specialAbility() laddas shield med ett värde (5–10).
    Nästa gång motståndaren attackerar Earth, anropas Earths version av takeDamage(),
    skölden dras av från skadan och shield nollställs igen.
    */

}

