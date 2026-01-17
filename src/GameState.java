import java.util.Scanner;

public class GameState {

    // Instance variables
    private final Scanner scan = new Scanner(System.in);
    private final Player player = new Player();
    private final Boss boss = new Boss();
    private int received;
    private String wl;

    // Constructor
    public GameState () {
        received = 0;
        wl = "";
    }

    // Starts the game loop
    public void play () {
        System.out.print("Move the selector with WASD and press anything to begin!");
        scan.nextLine();
        while (!isGameOver()) {
            startFight();
        }
        endGame();
    }

    public void startFight () {
        // Stats UI
        System.out.println();
        System.out.println("           Player                           Boss     ");
        System.out.println("      ---------------                 ---------------");
        System.out.println("      |  Health: " + player.getHealth() + " |                 |  Health: " + boss.getHealth() + " |");
        System.out.println("      |  Magic: " + player.getMagic() + "  |                 |  Magic: " + boss.getMagic() + "  |");
        System.out.println("      ---------------                 ---------------");
        System.out.println();
        battle();
    }

    public void battle () {
        // Player choices UI
        System.out.println("      -----------------------------------------------       ");
        System.out.println("      |           Attack             Magic          |       ");
        System.out.println("      |                                             |       ");
        System.out.println("      |           Defend             Heal           |       ");
        System.out.println("      -----------------------------------------------       ");
        System.out.print("Choose an option (a, m, d, h) : ");
        String choice = scan.nextLine();
        // Player picks attack
        if (choice.equalsIgnoreCase("a")) {
            System.out.println("      -----------------------------------------------");
            System.out.println("      |                     Sword                   |");
            System.out.println("      -----------------------------------------------");
            System.out.print("Choose an option (s) : ");
            String attack = scan.nextLine();
            // Player picks sword
            if (attack.equalsIgnoreCase("s")) {
                boss.takeDamage(5);
            }
        // Player picks magic
        } else if (choice.equalsIgnoreCase("m")) {
            System.out.println("      -----------------------------------------------");
            System.out.println("      |        Magic Missile      Thunderbolt       |");
            System.out.println("      |           Cost: 3          Cost: 20         |");
            System.out.println("      -----------------------------------------------");
            System.out.print("Choose an option (m, t): ");
            String magic = scan.nextLine();
            // Player picks Magic Missile
            if (magic.equalsIgnoreCase("m")) {
                if (player.useMagic(3)) {
                    boss.takeDamage(8);
                }
            }
            // Player picks Thunderbolt
            if (magic.equalsIgnoreCase("t")) {
                if (player.useMagic(20)) {
                    boss.takeDamage(50);
                }
            }
        // Player picks defend
        } else if (choice.equalsIgnoreCase("d")) {
            System.out.println("You will take 5 less damage this turn!");
            player.defend();
        // Player picks heal
        } else if (choice.equalsIgnoreCase("h")) {
            System.out.println("      -----------------------------------------------");
            System.out.println("      |            Health            Magic          |");
            System.out.println("      |          Cost: 20 M        Cost: 0 M        |");
            System.out.println("      -----------------------------------------------");
            System.out.print("Choose an option: ");
            String heal = scan.nextLine();
            // Player picks Health
            if (heal.equalsIgnoreCase("h")) {
                player.healHP();
            }
            // Player picks Magic
            if (heal.equalsIgnoreCase("m")) {
                player.healMagic();
            }
        } else {
            System.out.println("Please pick one of the options by typing in a single letter. Use a for attack, m for magic, d for defend, and h for heal.");
            System.out.println();
            battle();
        }
        switchTurn();

    }

    // Switches turn to the enemy and makes the player take the imposed damage
    public void switchTurn () {
        if (!boss.isDead()) {
            player.takeDamage(boss.enemyTurn());
            received = player.getPrevHealth() - player.getHealth();
            System.out.println("You take " + received + " damage!");
        }
    }

    // Checks if the game should be over whether the player or boss has died
    public boolean isGameOver () {
        if (!player.isAlive()) {
            wl = "lose";
            return true;
        }
        if (boss.isDead()) {
            wl = "win";
            return true;
        }
        return false;
    }

    // Triggers the end of the game and final print statements
    public void endGame () {
        if (wl.equals("lose")) {
            System.out.println("The player has been defeated!");
            System.out.println("You lose!");
        } else {
            System.out.println("The boss has been defeated!");
            System.out.println("You win!");
        }
    }
}