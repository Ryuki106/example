package game;

public class Game {
   private String name;
   private int hp;
   private int mp;
   private int attack;
   private int speed;
   private int difence;
   
   public Game(String name, int hp, int mp, int attack, int speed, int difence) {
	   this.name = name;
	   this.hp = hp;
	   this.mp = mp;
	   this.attack = attack;
	   this.speed = speed;
	   this.difence = difence;	   
   }
  
   public void setName(String name) {
	   this.name = name;
   }
   
   public void setHp(int hp) {
	   this.hp = hp;
   }
   
   public void setMp(int mp) {
	   this.mp = mp;	   
   }
   
   public void setAttack(int attack) {
	   this.attack = attack;	   
   }
   
   public void setSpeed(int speed) {
	   this.speed = speed;
   }
   
   public void setDffence(int diffence) {
	   this.difence = diffence;
   }
   
   
   public String getName() {
       return this.name; 
   }
   
   public int getHp() {
	   return this.hp;
   }
   
   public int getMp() {
	   return this.mp;
   }
   
   public int getAttack() {
	   return this.attack;
   }
   
   public int getSpeed() {
	   return this.speed;
   }
   
   public int getDifence() {
	   return this.difence;
   }
   
   public void status() {
	   System.out.println("こんにちは「"+name+"」さん");
	   System.out.println("ステータス");
	   System.out.println("HP:"+ hp );
	   System.out.println("MP:"+ mp );
	   System.out.println("攻撃力:"+ attack );
	   System.out.println("素早さ:"+ speed );
	   System.out.println("防御力:"+ difence );
	   System.out.println("さあ冒険に出かけよう！");	   
   }
   

}