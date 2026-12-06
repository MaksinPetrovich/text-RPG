package TEXTRPF;

import java.util.Scanner;

public class stasrt {
    public static void main(String[] args) {
        boolean startGame = true;
        Scanner sc = new Scanner(System.in);
        Player Bob = new Player("BOB", 40, 10, 5, 0);
        Gun ak_47 = new Gun("AK-47", 5);

        Entity goblin = new Entity("Fouty", 100, 1, 1, 1, 1, 50);
        Entity Niga = new Entity("Fouty", 100, 1, 1, 1, 1, 50);

        while (startGame) {
            if(Bob.getHP() <= 0 || goblin.getHP() <= 0){
                System.out.println("GG");
                startGame = false;
            }

            System.out.println("Var \n 1 - attack Entity \n 2 - regen HP \n 3 - level up \n 4 - chek your info");
            if (!sc.hasNextInt()) {
                System.out.println("nice try");
                return;
            }
            int var = sc.nextInt();
            if (var > 4) {
                System.out.println("no no no mstr fish");

            } else {

                switch (var) {
                    case 1:
                        Bob.playerInfo();
                        goblin.getInfo();
                        Bob.attack(goblin, ak_47);
                        if(goblin.getHP() <= 0){
                            goblin.playergetExp(Bob);
                            Bob.getLevel();
                        }else {
                        if (Math.random() < 0.5) {
                            System.out.println("DAMAGE: " + goblin.getName());
                            goblin.attack(Bob);
                        }}
                        break;
                    case 2:
                        Bob.regenHP();
                        Bob.playerInfo();
                        if (Math.random() > 0.99) {
                            System.out.println("DAMAGE: " + goblin.getName());
                            goblin.attack(Bob);
                        }
                        break;
                    case 3:
                        Bob.getLevel();
                        break;
                    case 4:
                        Bob.playerInfo();
                        Bob.infoInvetiry();
                        break;
                }

            }

        }
    }
}
