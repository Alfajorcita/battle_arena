import java.util.Random;

public abstract class Character {

   private String name;
   private int hp;
   private int minDamage;
   private int maxDamage;

   Random random = new Random();

   public Character(String name, int hp, int minDamage, int maxDamage) {
      this.name = name;
      this.hp = hp;
      this.minDamage = minDamage;
      this.maxDamage = maxDamage;
   }

   public String getName() {
      return name;
   }

   public int getHp() {
      return hp;
   }

   public int getMinDamage() {
      return minDamage;
   }

   public int getMaxDamage() {
      return maxDamage;
   }


   public int attack() {
      int damage = random.nextInt(minDamage, maxDamage + 1);
      return damage;
      }

      //int damage = random.nextInt(getMinDamage(), getMaxDamage() + 1);
      //System.out.println(name + " attacks with " + damage + " damage");
      //return damage;


   public int takeDamage(int damage) {
      hp = hp - damage;

      if (hp < 0) {
         hp = 0;
      }
      return hp;
   }

   public boolean isAlive() {
      if (hp > 0) {
         return true;
      }
      return false;
   }

   public abstract void specialAbility();


}











