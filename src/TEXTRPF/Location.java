package TEXTRPF;

public class Location {
    WLL mobList = new WLL("Big Jon");
    WLL weaponLootList = new WLL("Big Bob");
    Goblin goblin1 = new Goblin("Goblin", 10, 4, 2, 6, 1, 5, 2, "Common");
    Goblin goblin2 = new Goblin("Goblin", 11, 3, 1, 3, 1, 4, 1, "Common");
    Goblin goblin3 = new Goblin("Big Goblin", 9, 5, 1, 5, 2, 6, 2, "Rare");
    Goblin goblin4 = new Goblin("Goblin", 8, 2, 1, 2, 1, 2, 1, "Common");
    Ork ork1 = new Ork("Ork", 20, 7, 3, 12, 1, 10, 4, "Rare");
    Titan titan = new Titan("Titan", 100,45,20,100,5,47,34,"Epic");
    int number;

    Location(int number) {
        this.number = number;
    }

    public void forest() {

        double roll = Math.random() * 100;

        System.out.println(roll);

        //---MOB---\\


        //Common\\

        mobList.addCommonMobList(goblin1.getName(), goblin1.getHP(), goblin1.getMaxHP(), goblin1.getDmg(), goblin1.getLevel(), goblin1.getExp(), goblin1.getRarity());
        mobList.addCommonMobList(goblin2.getName(), goblin2.getHP(), goblin2.getMaxHP(), goblin2.getDmg(), goblin2.getLevel(), goblin2.getExp(), goblin2.getRarity());
        mobList.addCommonMobList(goblin4.getName(), goblin4.getHP(), goblin4.getMaxHP(), goblin4.getDmg(), goblin4.getLevel(), goblin4.getExp(), goblin4.getRarity());

        //Rare\\

        mobList.addRareMobList(ork1.getName(), ork1.getHP(), ork1.getMaxHP(), ork1.getDmg(), ork1.getLevel(), ork1.getExp(), ork1.getRarity());
        mobList.addRareMobList(goblin3.getName(), goblin3.getHP(), goblin3.getMaxHP(), goblin3.getDmg(), goblin3.getLevel(), goblin3.getExp(), goblin3.getRarity());

        //Epic\\
        mobList.addEpicMobList(titan.getName(),titan.getHP(),titan.getMaxHP(),titan.getExp(),titan.getLevel(),titan.getDmg(),titan.getRarity());


        //Legend\\



        //
        if (roll <= 70) {
            double roll1 = Math.random() * mobList.commonMobList.size();
            int apt = (int) roll1;
            System.out.println(mobList.commonMobList.get(apt));
        } else if (roll < 90) {
            double roll2 = Math.random() * mobList.rareMobList.size();
            int apt1 = (int) roll2;
            System.out.println(mobList.rareMobList.get(apt1));
        } else if (roll <= 100) {
            double roll3 = Math.random() * mobList.epicMobList.size();
            int apt2 = (int) roll3;
            System.out.println(mobList.epicMobList.get(apt2));
        }
    }


}
