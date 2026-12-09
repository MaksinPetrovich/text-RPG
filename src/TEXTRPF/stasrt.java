package TEXTRPF;

import java.util.Random;
import java.util.Scanner;

public class stasrt {
    public static void main(String[] args) {

        Random rad = new Random(101);
        WLL weaponLootList = new WLL("BigBOB");
//   test Loot System

        // reg weapon
        Weapon a = new Weapon("a", 1,1,1,"Common");
        Weapon b = new Weapon("b", 1,1,1,"Common");
        Weapon c = new Weapon("c", 1,1,1,"Common");
        Weapon s = new Weapon("s",5,2,4,"Legend");
        Weapon f = new Weapon("f",2,34,4,"Rare");

        weaponLootList.addWeaponOnCommonList(a.getName(),a.getRarity(),a.getDmg(),a.getLevel());
        weaponLootList.addWeaponOnCommonList(b.getName(),b.getRarity(),b.getDmg(),b.getLevel());
        weaponLootList.addWeaponOnCommonList(c.getName(),c.getRarity(),c.getDmg(),c.getLevel());
        weaponLootList.addWeaponOnLegendList(s.getName(),s.getRarity(),s.getDmg(),s.getLevel());
        weaponLootList.addWeaponOnRareList(f.getName(),f.getRarity(),f.getDmg(),f.getLevel());
        rad.ints(0,99);




    }
}