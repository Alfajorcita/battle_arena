public abstract class Character {

  private  String name;
  private  int health;
  private  int attackDamage;
  private  int healingSelf;


    public Character(String name, int health, int attackDamage, int healingSelf) {
        this.name = name;
        this.health = health;
        this.healingSelf = healingSelf;
        this.attackDamage = attackDamage;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealingSelf() {
        return healingSelf;
    }


    public void attack(Character target) {
        int attackDamage = (int) (Math.random() * 11) + 5; //Eller om varje karaktär får köra override och tillämpa den själv?
        target.setHealth(target.getHealth() - attackDamage);

        System.out.println(getName() + " attacks "
                + target.getName() + " with " + attackDamage + " damage");
    }

    public abstract void specialAttack(Character target);

    public void defense (Character target) {
        System.out.println(getName() + " defends itself!");
        //Skriv lämplig kod för hur karaktären ska skydda sig.
        // Antingen skyddar helt från motståndarens attack, eller delvis
    }

    public abstract void heal();

}
