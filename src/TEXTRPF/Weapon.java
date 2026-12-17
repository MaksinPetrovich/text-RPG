package TEXTRPF;

import java.text.Format;
import java.text.Normalizer;


public class Weapon {
    private final String error1 = "Error 123";
    private String name;
    private int dmg;
    private int level;
    private int DmgG;
    private String rarity;
    private int IDItem;

    Weapon(String name, int dmg, int level, int DmgG,String rarity,int IDItem) {
        if (IDItem < 100000 || IDItem > 100500){
            System.out.println("no no no mr.Fish");
            return;
        }else {
            if (level > 1) {
                for (int a = 1; a < level; a++) {
                    dmg += DmgG;
                }
            }
            this.name = name;
            this.dmg = dmg;
            this.level = level;
            this.rarity = rarity;
        }
            this.IDItem = IDItem;

    }

    public int getDmg() {
        return dmg;
    }

    public String getName() {
        return name;
    }

    public void info() {
        System.out.println("\n Weapon: " + name + "|  damage: " + dmg + "|  Level: " + level + " |  Rarity: " + rarity );
    }

    public void FullInfoWeapon() {
        System.out.println("Name |" + name + "\n Damage |" + dmg + "\n level |" + level + "\n Rarity |" + rarity);
    }

    public String getRarity() {
        return rarity;
    }

    public void setDmg(int dmg) {
        this.dmg = dmg;
    }

    public int getLevel() {
        return level;
    }

    public int getIDItem() {
        return IDItem;
    }

}
