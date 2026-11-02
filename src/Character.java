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

   public abstract int attack();//
   //vi behöver inte att den här metoden är abstrakt.
   // Vi deklarerar den en gång och sedan ärver subklasserna den.
   //för att alla karaktärer implementerar det på samma sätt.

   public abstract boolean isAlive();//samma här

   public abstract void SpecialAbility();//ja, den här metoden måste vara abstrakt

   public abstract void specialAbility();

   //aktiveras när ett vilkor uppfyllt. vi funderar lite på

}











