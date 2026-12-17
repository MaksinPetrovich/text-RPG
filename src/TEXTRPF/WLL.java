package TEXTRPF;

import java.util.ArrayList;
import java.util.List;

public class WLL {
    private String name;

    WLL(String name) {
        this.name = name;
    }
    // weapon loot list (WLL) \\

    List<String> commonList = new ArrayList<>();

    List<String> rareList = new ArrayList<>();

    List<String> epicList = new ArrayList<>();

    List<String> mythicList = new ArrayList<>();

    List<String> legendList = new ArrayList<>();

    public void addWeaponOnCommonList(String name, String rarity, int dmg, int level) {
        if (!rarity.equals("Common")) {
            System.out.println("no no no mr Fish");
        } else {
            commonList.add("\n| Name: " + name + "| Rarity: " + rarity + "| Damage: " + dmg + "| Level: " + level + "\n");
        }
    }

    public void addWeaponOnRareList(String name, String rarity, int dmg, int level) {
        if (!rarity.equals("Rare")) {
            System.out.println("no no no mr Fish");
        } else {
            rareList.add("\n| Name: " + name + "| Rarity: " + rarity + "| Damage: " + dmg + "| Level: " + level + "\n");
        }
    }

    public void addWeaponOnEpicList(String name, String rarity, int dmg, int level) {
        if (!rarity.equals("Epic")) {
            System.out.println("no no no mr Fish");
        } else {
            epicList.add("\n| Name: " + name + "| Rarity: " + rarity + "| Damage: " + dmg + "| Level: " + level + "\n");
        }
    }

    public void addWeaponOnMythicList(String name, String rarity, int dmg, int level) {
        if (!rarity.equals("Mythic")) {
            System.out.println("no no no mr Fish");
        } else {
            mythicList.add("\n| Name: " + name + "| Rarity: " + rarity + "| Damage: " + dmg + "| Level: " + level + "\n");
        }
    }

    public void addWeaponOnLegendList(String name, String rarity, int dmg, int level) {
        if (!rarity.equals("Legend")) {
            System.out.println("no no no mr Fish");
        } else {
            legendList.add("\n| Name: " + name + "| Rarity: " + rarity + "| Damage: " + dmg + "| Level: " + level + "\n");
        }
    }

    public void readWeaponCommonList() {
        System.out.println("---CommonList---");
        System.out.println(commonList);

    }

    public void readWeaponRareList() {
        System.out.println("---RareList---");
        System.out.println(rareList);

    }

    public void readWeaponEpicList() {
        System.out.println("---EpicList---");
        System.out.println(epicList);

    }

    public void readWeaponMythicList() {
        System.out.println("---MythicList---");
        System.out.println(mythicList);

    }

    public void readWeaponLegendList() {
        System.out.println("---LegendList---");
        System.out.println(legendList);

    }

    public void readAllWeaponList() {
        readWeaponCommonList();
        readWeaponRareList();
        readWeaponEpicList();
        readWeaponMythicList();
        readWeaponLegendList();
    }
// MOB List  \\

    List commonMobList = new ArrayList<>();

    List rareMobList = new ArrayList<>();

    List epicMobList = new ArrayList<>();

    List legendMobList = new ArrayList<>();

    public void addCommonMobList(String name, int HP,int maxHP,int dmg,int level,int exp,String rarity) {
        if (!rarity.equals("Common")) {
            System.out.println("no no no mr Fish");
        } else {
            commonMobList.add("| Name " + name + "| Hp  " + HP + " / " + maxHP + "| dmg " + dmg + "| level " + level + "| exp " + exp +"\n");
        }
    }

    public void addRareMobList(String name, int HP, int maxHP, int dmg, int level, int exp, String rarity) {
        if (!rarity.equals("Rare")) {
            System.out.println("no no no mr Fish");
        } else {
            rareMobList.add("| Name " + name + "| Hp  " + HP + " / " + maxHP + "| dmg " + dmg + "| level " + level + "| exp " + exp +"\n");
        }
    }

    public void addEpicMobList(String name, int HP, int maxHP, int dmg, int level, int exp, String rarity) {
        if (!rarity.equals("Epic")) {
            System.out.println("no no no mr Fish");
        } else {
            epicMobList.add("| Name " + name + "| Hp  " + HP + " / " + maxHP + "| dmg " + dmg + "| level " + level + "| exp " + exp +"\n");
        }
    }

    public void addLegendMobList(String name, int HP, int maxHP, int exp, int level, int dmg, String rarity){
        if (!rarity.equals("Legend")) {
            System.out.println("no no no mr Fish");
        } else {
            legendMobList.add("| Name " + name + "| Hp  " + HP + " / " + maxHP + "| dmg " + dmg + "| level " + level + "| exp " + exp +"\n");
        }
    }

    public void readMobCommonList() {
        System.out.println("---CommonList---");
        System.out.println(commonMobList);

    }

    public void readMobRareList() {
        System.out.println("---RareList---");
        System.out.println(rareMobList);

    }

    public void readMobEpicList() {
        System.out.println("---EpicList---");
        System.out.println(epicMobList);

    }

    public void readMobLegendList() {
        System.out.println("---LegendList---");
        System.out.println(legendMobList);

    }

    public void readAllMobList() {
        readMobCommonList();
        readMobRareList();
        readMobEpicList();
        readMobLegendList();
    }


}

