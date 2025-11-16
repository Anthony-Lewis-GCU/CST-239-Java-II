package app;

import java.util.*;

/**
 * The SuperHero class represents a generic superhero character.
 * It serves as a base class for specific heroes like Batman and Superman.
 * Each hero has attributes such as name, health, damage dealt, status, and stall turns,
 * and includes methods for attacking, taking damage, and triggering super abilities.
 */
public class SuperHero {
    
    // Hero's name
    private String name;
    
    // Current status of the hero: "Active" or "Stunned"
    private String status;
    
    // Hero's current health points
    private int health;
    
    // Flag indicating whether the hero is dead
    private boolean isDead = false;
    
    // Number of turns the hero is stunned and cannot act
    private int stallTurns = 0;
    
    // Damage dealt in the current turn
    private int damageDealt;
    
    // Total damage dealt so far
    private int damageTotal;
    
    // Threshold for triggering the hero's super ability
    private static final int SUPER_THRESHOLD = 100;
    
    /**
     * Constructor for the SuperHero class.
     * Initializes the hero's name, health, total damage, and status.
     *
     * @param name   The name of the hero
     * @param health The initial health value for the hero
     */
    public SuperHero(String name, int health) {
        this.name = name;
        this.health = health;
        this.damageTotal = 0;
        this.status = "Active"; // Default status is Active
    }
    
    /**
     * Getter for the hero's name.
     *
     * @return The hero's name
     */
    public String getName() {
        return this.name;
    }
    
    /**
     * Getter for the hero's status.
     *
     * @return The hero's current status: "Active" or "Stunned"
     */
    public String getStatus() {
        return this.status;
    }
    
    /**
     * Getter for the hero's current health.
     *
     * @return The hero's health points
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Getter for the damage dealt in the current turn.
     *
     * @return Damage dealt this turn
     */
    public int getDamageDealt() {
        return this.damageDealt;
    }
    
    /**
     * Getter for the total damage dealt so far.
     *
     * @return Total cumulative damage dealt by the hero
     */
    public int getDamageTotal() {
        return this.damageTotal;
    }
    
    /**
     * Performs a normal attack on an opponent.
     * If the hero is stunned (stallTurns > 0), they cannot attack this turn.
     * Otherwise, random damage between 1 and 10 is calculated and applied to the opponent.
     *
     * @param opponent The hero being attacked
     */
    public void attack(SuperHero opponent) {
        if (this.stallTurns > 0) {
            // Hero is stunned: cannot act
            this.status = "Stunned";          
            System.out.println();              // Optional spacing for display
            this.damageDealt = 0;             // No damage dealt this turn
            this.stallTurns--;                // Reduce stun duration by 1
            return;
        } else {
            // Hero can act normally
            this.status = "Active";
            
            // Generate random damage between 1 and 10
            Random rand = new Random();
            int damage = rand.ints(1, (10+1)).findFirst().getAsInt();
            
            // Apply the damage to the opponent's health
            opponent.DetermineHealth(damage);
            
            // Update this hero's damage statistics
            this.damageTotal += damage;
            this.damageDealt = damage;
        }
    }
    
    /**
     * Checks whether the hero is dead.
     *
     * @return True if the hero's health is 0, otherwise false
     */
    public boolean isDead() {
        return this.isDead;
    }
    
    /**
     * Private helper method to adjust the hero's health when taking damage.
     * Marks the hero as dead if health drops to 0 or below.
     *
     * @param damage The amount of damage to apply
     */
    private void DetermineHealth(int damage) {
        if(this.health - damage <= 0) {
            this.health = 0;
            this.isDead = true;  // Hero is dead
        } else {
            this.health = this.health - damage;
        }
    }
    
    /**
     * Applies a specific amount of damage to the hero.
     *
     * @param damage The damage to apply
     */
    public void applyDamage(int damage) {
        DetermineHealth(damage);
    }
    
    /**
     * Checks if the hero can trigger their super ability.
     * Super ability becomes available if total damage dealt exceeds SUPER_THRESHOLD.
     *
     * @return True if super can be triggered, false otherwise
     */
    public boolean canTriggerSuper() {
        return damageTotal > SUPER_THRESHOLD;
    }
    
    /**
     * Resets the hero's super gauge after using a super ability.
     */
    public void resetSuperGauge() {
        this.damageTotal = 0;
    }    

    /**
     * Sets the number of turns the hero is stunned and cannot act.
     *
     * @param turns Number of turns to stall the hero
     */
    public void stallForTurns(int turns) {
        this.stallTurns = turns;
    }
}
