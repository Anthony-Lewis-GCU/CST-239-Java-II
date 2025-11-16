package app;

/**
 * The Superman class represents the Superman hero.
 * It extends the SuperHero class and inherits its attributes and methods.
 * Superman has a special attack called GravitySlam.
 */
public class Superman extends SuperHero {

    /**
     * Constructor for Superman.
     * Calls the parent SuperHero constructor to set the hero's name and initial health.
     *
     * @param health Initial health value for Superman
     */
    public Superman(int health) {
        super("Superman", health); // Set name as "Superman" and health as provided
    }

    /**
     * GravitySlam is Superman's special attack.
     * It deals 30 damage to the opponent and stuns them for 1 turn.
     * The method also prints flavor text to describe the action.
     *
     * @param opponent The hero being attacked by Superman
     */
    public void GravitySlam(SuperHero opponent) {
        // Flavor text describing the super attack
        System.out.println("Superman lifts batman into the sky and slams him back down into the ground!");
        System.out.println("    Batman is stunned for 1 turn!"); // Notification that opponent is stunned

        opponent.applyDamage(30);  // Apply 30 damage to the opponent
        opponent.stallForTurns(1); // Set opponent's stallTurns to 1 so they cannot act next turn
    }
}
