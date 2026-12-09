package TEXTRPF;


import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    int HP;
    private int maxHP;
    private int growHP;
    private int exp;
    private int limitExp = 100;
    private int level;

    Player(String name, int HP, int growHP, int exp, int level) {
        this.name = name;
        this.growHP = growHP;
        this.maxHP = HP;
        this.HP = HP;
        this.exp = exp;
        this.level = level;
    }

    List<String> invetiry = new ArrayList<>();


    public void addItem(String name) {
        invetiry.add(name);
    }

    public void dalitItem(String name) {
        invetiry.remove(name);
    }

    public void infoInvetiry() {
        System.out.println(invetiry.size());
        System.out.println(" [items]  ->" + invetiry);

    }

    public void playerInfo() {
        System.out.println("\nName: " + name + "| HP [" + HP + "/" + maxHP + "]\n |  Exp  [" + exp + "/ " + limitExp + " ]");
    }

    public void attack(Mob attack, Weapon weapon) {
        attack.takeDamageMob(weapon.getDmg());
        attack.getInfo();
    }

    public void getLevel() {
        if (exp >= limitExp) {
            exp -=limitExp;
            level++;
            limitExp += 34;
            HP += growHP;
        }else {
            System.out.println("You dont have exp: " + exp + "/" + limitExp);
        }
    }

    public void addExp(int exp) {
        this.exp = exp;
    }

    public void regenHP(){
        HP = Math.min(HP + 15,maxHP);
    }

    public int getHP() {
        return HP;
    }

    public void getDamage(int damage){
        HP -= damage;
    }
}