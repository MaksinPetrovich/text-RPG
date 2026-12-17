package TEXTRPF;

// ID Weapon start 100000 finish 100500

public class stasrt {
    public static void main(String[] args) {
        Location location = new Location(1);
        Player a = new Player("Bob",1,1,1,1);
        Weapon sword = new Weapon("Test",1,1,1,"Common",100000);
        Weapon katana = new Weapon("Katana",100,20,4,"Legend",100001);
        a.addWeaponInvet(sword);
        a.addWeaponInvet(katana);
        a.veryBigInfoForPL();
        a.dalitItem(sword);

        a.EquopAttackSloots(katana);
        a.veryBigInfoForPL();
        a.UnqipAttackSloot(katana);
        a.veryBigInfoForPL();
        location.forest();
    }
}