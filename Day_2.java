import java.util.Scanner;

class Zombie{
String zombieName;
int health;
int attackPower;

Zombie(String zombieName,int health,int attackPower){
this.zombieName=zombieName;
this.health=health;
this.attackPower=attackPower;
}

public void attackPlayer(Player p){
p.playerHealth-=attackPower;

System.out.println(zombieName+" attacked player!");
System.out.println("Player Health Left : "+p.playerHealth);
}
}

class WalkerZombie extends Zombie{

WalkerZombie(){
super("Walker Zombie",80,10);
}
}

class RunnerZombie extends Zombie{

RunnerZombie(){
super("Runner Zombie",100,20);
}
}

class BossZombie extends Zombie{

BossZombie(){
super("Boss Zombie",200,40);
}
}

class Player{

String playerName;
int playerHealth;
int weaponDamage;

Player(String playerName,int playerHealth,int weaponDamage){
this.playerName=playerName;
this.playerHealth=playerHealth;
this.weaponDamage=weaponDamage;
}

public void attackZombie(Zombie z){

z.health-=weaponDamage;

System.out.println(playerName+" attacked "+z.zombieName);
System.out.println(z.zombieName+" Health Left : "+z.health);
}
}

public class Day_2{

public static void main(String[] args){

Scanner sc=new Scanner(System.in);

System.out.print("Enter Player Name: ");
String name=sc.nextLine();

Player p=new Player(name,150,35);

Zombie z1=new WalkerZombie();
Zombie z2=new RunnerZombie();
Zombie z3=new BossZombie();

System.out.println("GAME STARTED");

p.attackZombie(z1);
z1.attackPlayer(p);

p.attackZombie(z2);
z2.attackPlayer(p);

p.attackZombie(z3);
z3.attackPlayer(p);

if(p.playerHealth<=0){

System.out.println("GAME OVER");

}else if(z3.health<=0){

System.out.println("YOU SAVED THE CITY");

}else{

System.out.println("Boss Zombie Still Alive");
}


}
}