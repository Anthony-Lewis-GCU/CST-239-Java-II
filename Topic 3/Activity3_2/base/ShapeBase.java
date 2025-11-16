package base;

/**
 * The ShapeBase class serves as a base class for all shapes.
 * It implements the ShapeInterface and provides common properties
 * such as name, width, and height. This class can be extended by
 * specific shape classes (e.g., Rectangle, Triangle, Circle) that
 * override the calculateArea() method.
 */
public class ShapeBase implements ShapeInterface {

    /** The name of the shape */
	protected String name;
    
    /** The width of the shape (usage depends on the specific shape) */
	protected int width;
    
    /** The height of the shape (usage depends on the specific shape) */
	protected int height;
	
    /**
     * Default constructor for ShapeBase.
     * No initialization is performed; member variables are left at default values.
     */
	public ShapeBase() {
		// No initialization required
	}
	
    /**
     * Non-default constructor for ShapeBase.
     * Initializes the name, width, and height of the shape.
     *
     * @param name   The name of the shape
     * @param width  The width of the shape
     * @param height The height of the shape
     */
	public ShapeBase(String name, int width, int height) {
		this.name = name;
		this.width = width;
		this.height = height;
	}
	
    /**
     * Getter for the name of the shape.
     *
     * @return The name of the shape
     */
	public String getName() {
		return this.name;
	}
	
    /**
     * Default implementation of calculateArea().
     * Returns -1 to indicate that the base class does not know how
     * to calculate an area. Subclasses should override this method
     * with specific calculations.
     *
     * @return -1, indicating no area calculation is implemented
     */
	@Override
	public int calculateArea() {
		return -1;
	}
}