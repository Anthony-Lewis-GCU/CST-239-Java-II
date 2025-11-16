package app;

import java.util.Random;

/**
 * The Game class runs a simple turn-based battle between Batman and Superman.
 * It initializes the heroes, manages the turn sequence, triggers super attacks,
 * handles attacks and stuns, and prints damage reports after each round.
 */
public class Game {
	/**
	 * Default constructor for the Game class.
	 * Initializes the Game object.
	 * Not used in this program since the main method is static.
	 */
	public Game() {
	    // No initialization needed
	}

	/**
	 * The main method is the entry point of the program.
	 * It creates the hero objects, runs the battle loop, and displays the results.
	 *
	 * @param args Command-line arguments (not used in this program)
	 */
    public static void main(String[] args) {
        Random rand = new Random();

        // Generate random starting health for both Superman and Batman
        int supermanHealth = rand.nextInt(1000) + 1;
        int batmanHealth = rand.nextInt(1000) + 1;

        // Notify that heroes are being created
        System.out.println("Creating our Super Heroes............");
        
        // Instantiate Superman and Batman with random health values
        Superman superman = new Superman(supermanHealth);
        Batman batman = new Batman(batmanHealth);
        System.out.println("Super Heroes created..");

        // Notify that the game is starting
        System.out.println("Running our game..........");
        System.out.println("");

        // Print the starting health of each hero
        System.out.println("Starting Stats..........");
        System.out.println("Batman: " + batman.getHealth() + " HP");
        System.out.println("Superman: " + superman.getHealth() + " HP");
        System.out.println("");

        // Main game loop continues until either hero is dead
        while(!superman.isDead() && !batman.isDead()) {

            // Check if Batman can trigger his super attack
            if (batman.canTriggerSuper()) {
                batman.ThrowBatarangs(superman); // Batman's special attack that stuns opponent
                batman.resetSuperGauge();        // Reset Batman's super gauge after using super
            }

            // Check if Superman can trigger his super attack
            if (superman.canTriggerSuper()) {
                superman.GravitySlam(batman);   // Superman's special attack that stuns opponent and deals damage
                superman.resetSuperGauge();      // Reset Superman's super gauge after using super
            }

            // Perform normal attacks for both heroes
            batman.attack(superman);   // Batman attacks Superman
            superman.attack(batman);   // Superman attacks Batman

            // Print the damage report for the current turn
            printDamageReport(batman, superman);

            // Add blank lines for formatting between rounds
            System.out.println("");   
            System.out.println("");   

            // Check if Superman has died after the attacks
            if(superman.isDead()) {
                System.out.println("Batman defeated Superman!!");
            }

            // Check if Batman has died after the attacks
            if(batman.isDead()) {
                System.out.println("Superman defeated Batman!!");
            }
        }
    }

    /**
     * Prints a formatted damage report showing health, damage dealt this turn,
     * total damage dealt so far, and status (Ready or Stunned) for both heroes.
     *
     * @param batman    The Batman hero object
     * @param superman  The Superman hero object
     */
    public static void printDamageReport(SuperHero batman, SuperHero superman) {
        // Print table headers
        System.out.printf("%-10s  %-10s  %-10s  %-15s  %-10s%n", 
                          "Hero", "Health", "Damage", "Total Damage", "Status");
        System.out.println("--------------------------------------------------------------");

        // Print Batman's stats
        System.out.printf("%-10s  %-10d  %-10d  %-15d  %-10s%n", 
                          batman.getName(), batman.getHealth(), batman.getDamageDealt(), batman.getDamageTotal(), batman.getStatus());

        // Print Superman's stats
        System.out.printf("%-10s  %-10d  %-10d  %-15d  %-10s%n", 
                          superman.getName(), superman.getHealth(), superman.getDamageDealt(), superman.getDamageTotal(), superman.getStatus());
    }
}