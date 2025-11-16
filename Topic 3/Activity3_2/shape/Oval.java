package shape;

import base.ShapeBase;

/**
 * The Oval class represents an oval (ellipse) shape.
 * It extends the ShapeBase class and provides a specific
 * implementation for calculating the area of an oval.
 */
public class Oval extends ShapeBase {

    /**
	 * Default constructor for Oval.
	 */
	public Oval() {
		// No initialization required
	}
	
	/**
     * Non-default constructor for Oval.
     * Initializes the oval with a name, width (semi-major axis), and height (semi-minor axis).
     *
     * @param name   The name of the oval
     * @param width  The semi-major axis of the oval
     * @param height The semi-minor axis of the oval
     */
    public Oval(String name, int width, int height) {
        super(name, width, height);
    }

    /**
     * Calculates the area of the oval using the formula:
     * area = π * a * b, where a = width (semi-major), b = height (semi-minor)
     *
     * @return The calculated area of the oval as an integer
     */
    @Override
    public int calculateArea() {
        double area = Math.PI * width * height; // width = a, height = b
        return (int) Math.round(area);
    }
}