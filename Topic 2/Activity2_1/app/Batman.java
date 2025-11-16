package app;

/**
 * The Batman class represents the Batman hero.
 * It extends the SuperHero class, inheriting all attributes and methods from SuperHero.
 * Batman has a special attack called ThrowBatarangs.
 */
public class Batman extends SuperHero {

    /**
     * Constructor for Batman.
     * Calls the parent SuperHero constructor to set the hero's name and initial health.
     *
     * @param health Initial health value for Batman
     */
    public Batman(int health) {
        super("Batman", health); // Set name as "Batman" and health as provided
    }

    /**
     * ThrowBatarangs is Batman's special attack.
     * It stuns the opponent for 3 turns and prints flavor text to describe the attack.
     *
     * @param opponent The hero being attacked or stunned by Batman
     */
    public void ThrowBatarangs(SuperHero opponent) {
        // Flavor text describing the super attack
        System.out.println("Batman throws kryptonite Batarangs!");
        System.out.println("    Superman is stalled for 3 turns!"); // Notification that opponent is stunned

        // Apply the stun effect by setting opponent's stallTurns to 3
        opponent.stallForTurns(3); 
    }
}
