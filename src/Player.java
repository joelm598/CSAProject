public class Player {

    // Instance variables
    private int health;
    private int prevHealth;
    private int magic;
    private boolean defend;

    // Constructor
    public Player () {
        health = 50;
        prevHealth = 50;
        magic = 30;
        defend = false;
    }

    // Getters for stat UI
    public int getHealth() {
        return health;
    }
    public int getMagic() {
        return magic;
    }
    // Getter for damage taken UI
    public int getPrevHealth() {
        return prevHealth;
    }

    // Reducing magic when using spells
    public boolean useMagic (int mana) {
        if (mana <= magic) {
            magic -= mana;
            return true;
        } else {
            System.out.println("Not enough magic!");
            return false;
        }
    }

    // Defend command
    public void defend () {
        defend = true;
    }

    // Heal HP command that checks if heal goes above HP cap
    public void healHP () {
        if (magic == 30) {
            if ((health + 25) > 50) {
                health = 50;
                System.out.println("You healed to max HP!");
                magic -= 30;
            } else {
                health += 25;
                System.out.println("You healed 25 HP!");
                magic -= 30;
            }
        } else {
            System.out.println("Not enough magic!");
        }
    }

    // Heal Magic command that checks if heal goes above Magic cap
    public void healMagic () {
        if ((magic + 20) > 30) {
            magic = 30;
            System.out.println("You restored your magic to full!");
        } else {
            magic += 20;
            System.out.println("You restored your magic by 20 points!");
        }
    }

    // Makes the Player take damage
    public void takeDamage (int damage) {
        prevHealth = health;
        // If damage is less than 5 and defend is active, makes sure that the damage taken is not negative
        if (defend) {
            if ((damage - 5) > 0) {
                health -= 1;
                defend = false;
            } else {
                defend = false;
            }
        } else {
            health -= damage;
        }
    }

    // Checks is Player is alive
    public boolean isAlive () {
        return health > 0;
    }

}