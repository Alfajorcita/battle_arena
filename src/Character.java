public abstract class Character {

   private String name;
   private int HP;
   private int minDamage;
   private int maxDamage;

   public Character(String name, int HP, int minDamage, int maxDamage) {
      this.name = name;
      this.HP = HP;
      this.minDamage = minDamage;
      this.maxDamage = maxDamage;
   }

   public String getName() {
      return name;
   }

   public int getHP() {
      return HP;
   }

   public int getMinDamage() {
      return minDamage;
   }

   public int getMaxDamage() {
      return maxDamage;
   }

   public abstract void attack()

     //public boolean is Alive()
   //if(HP>0){
      //return false
   }
      //return true

   //public void SpecialAbility()
      //aktiveras när ett vilkor uppfyllt. vi funderar lite på

//}










