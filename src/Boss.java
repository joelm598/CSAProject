public class Boss {

    // Instance variables
    private int health;
    private int magic;

    // Constructor
    public Boss () {
        health = 300;
        magic = 20;
    }

    // Getters for stat UI
    public int getHealth() {
        return health;
    }
    public int getMagic() {
        return magic;
    }

    // Makes the boss take damage
    public void takeDamage (int damage) {
        health -= damage;
        System.out.println("Boss takes " + damage + " damage!");
    }

    // Selects the boss's turn. Boss restores magic when low or attacks randomly otherwise.
    public int enemyTurn() {
        if (magic < 5) {
            System.out.println("Boss used Magic Regen!");
            magic += 10;
            return 0;
        }
        int attackChoice = (int) (Math.random() * 3);
        if (attackChoice == 0) {
            System.out.println("Boss attacked using Fireball!");
            magic -= 2;
            return 4;
        }
        if (attackChoice == 1) {
            System.out.println("Boss attacked using Eldritch Blast!");
            magic -= 4;
            return 6;
        }
        if (attackChoice == 2) {
            System.out.println("Boss attacked using Frost Breath!");
            magic -= 1;
            return 3;
        }
        return 0;
    }

    // Checks if the boss is dead
    public boolean isDead () {
        return health <= 0;
    }
}