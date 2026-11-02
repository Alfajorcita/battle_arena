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

   public abstract int attack();

   public abstract boolean isAlive();


   //public void SpecialAbility()
      //aktiveras när ett vilkor uppfyllt. vi funderar lite på

}











