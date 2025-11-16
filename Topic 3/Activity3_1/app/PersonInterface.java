package app;

/**
 * The PersonInterface defines behaviors that any implementing Person class
 * must provide. It includes methods for walking and running actions,
 * as well as checking the current movement status.
 */
public interface PersonInterface {	

    /**
     * Simulates walking behavior for the implementing class.
     * This method should update the walking and running states accordingly.
     */
	public void walk();

    /**
     * Simulates running behavior for the implementing class.
     * This method should update the running state accordingly.
     */
	public void run();

    /**
     * Checks if the implementing class is currently walking.
     *
     * @return True if the object is walking, false otherwise
     */
	public boolean isWalking();

    /**
     * Checks if the implementing class is currently running.
     *
     * @return True if the object is running, false otherwise
     */
	public boolean isRunning();
}