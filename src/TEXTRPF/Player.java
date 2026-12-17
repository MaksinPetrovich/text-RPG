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

    List<String> attackSloot = new ArrayList<>();


    public void addWeaponInvet(Weapon target) {
        invetiry.add(String.valueOf(target.getIDItem()));
    }

    public void dalitItem( Weapon target) {
        invetiry.remove(String.valueOf(target.getIDItem()));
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

    public void addWeaponInSloot(Weapon target){
        attackSloot.add(String.valueOf(target.getIDItem()));
    }
    
    public void removeWeaponInSloot(Weapon target){
        attackSloot.remove(String.valueOf(target.getIDItem()));
    }


    public void getIdexWeapon(){
        attackSloot.getFirst();
    }

    public void veryBigInfoForPL(){
        System.out.println("\nInvetar");
        System.out.println(invetiry);
        System.out.println("\n attackSloot");
        System.out.println(attackSloot);

    }

    public void returnWeaponInInvet(){
        if(attackSloot.isEmpty() && invetiry.isEmpty()){
            System.out.println("No no no");
        }else {
            attackSloot.removeFirst();
        }

    }

    public void EquopAttackSloots(Weapon target){
        invetiry.remove(String.valueOf(target.getIDItem()));
        attackSloot.add(String.valueOf(target.getIDItem()));
    }

    public void UnqipAttackSloot(Weapon target){
        attackSloot.remove(String.valueOf(target.getIDItem()));
        invetiry.add(String.valueOf(target.getIDItem()));
    }
}