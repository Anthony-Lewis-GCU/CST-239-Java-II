package app;

/**
 * The Game class demonstrates the use of polymorphism with weapons.
 * It creates an array of WeaponInterface objects (Bomb and Gun)
 * and fires them using a helper method. This class contains the main
 * entry point for execution.
 */
public class Game {

    /**
     * Default constructor for Game.
     * No special initialization is required.
     */
    public Game() {
        // No initialization needed
    }

    /**
     * Main method serves as the entry point for the program.
     * It creates an array of weapons and fires each one.
     *
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        WeaponInterface[] weapons = new WeaponInterface[2];
        weapons[0] = new Bomb();
        weapons[1] = new Gun();
        
        // Fire all weapons
        for (int x = 0; x < weapons.length; ++x) {
            fireWeapon(weapons[x]);
        }
    }

    /**
     * Fires a weapon using the WeaponInterface methods.
     * If the weapon is a Bomb, a special message is printed.
     *
     * @param weapon The weapon to be fired, must implement WeaponInterface
     */
    private static void fireWeapon(WeaponInterface weapon) {
        if (weapon instanceof Bomb) {
            System.out.println("--------> I am a Bomb.");
        }
        
        weapon.activate(true);
        weapon.fireWeapon(5);
    }
}