package TEXTRPF;

public class Mob {

    private int HPgrow;
    private int DMGgrow;
    private String name;
    private int HP;
    private int maxHP;
    private int dmg;
    private int level;
    private int exp;
    private int EXPg;
    private boolean isDead = false;

    Mob(String name, int HP, int dmg, int DMGgrow, int HPgrow, int level, int EXPg, int exp) {


        if (level > 1) {
            for (int a = 1; a < level; a++) {
                HP += HPgrow;
                dmg += DMGgrow;
                exp += EXPg;
            }
        }
        this.exp = exp;
        this.name = name;
        this.HP = HP;
        this.maxHP = HP;
        this.level = level;
        this.dmg = dmg;
        this.EXPg = EXPg;
        this.DMGgrow = DMGgrow;
        this.HPgrow = HPgrow;





    }

    public void playergetExp(Player target) {
        if (isDead) {
            System.out.println("this is your text dead");
            return;
        }
        if (HP <= 0) {
            target.addExp(exp);
        } else {
            System.out.println("Entity is alive");
            isDead = true;
        }
    }

    public void takeDamageMob(int damage) {
        HP -= damage;
        System.out.println(name + ": your text " + HP + "/" + maxHP);
        if (HP <= 0) {
            System.out.println(name + " yout text");
        }
    }

    public void getInfo() {
        System.out.println("Name  " + name + "| HP  " + HP + "/" + maxHP + "| level  " + level + "|  Damage " + dmg);
    }

    public int getHP() {
        return HP;
    }

    public boolean live() {
        if (isDead == false) {
        } else {
        }
        return true;
    }

    public void attack(Player target) {
        target.getDamage(dmg);
        System.out.println("your text");
    }

    public String getName() {
        return name;
    }

    public void getFullInfo() {
        System.out.println("Hp  " + HP + " / " + maxHP + "\n dmg " + dmg + "\n level " + level + "\n exp " + exp );
    }
}

