package base;

/**
 * The ShapeInterface defines a contract for all shape classes.
 * Any class implementing this interface must provide an implementation
 * for the calculateArea() method, which returns the area of the shape.
 */
public interface ShapeInterface {

    /**
     * Calculates the area of the shape.
     *
     * @return The area of the shape as an integer
     */
	int calculateArea();
}
