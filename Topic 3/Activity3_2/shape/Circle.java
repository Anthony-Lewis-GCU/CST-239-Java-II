package shape;

import base.ShapeBase;

/**
 * The Circle class represents a circle shape.
 * It extends the ShapeBase class and provides a specific
 * implementation for calculating the area of a circle.
 */
public class Circle extends ShapeBase {

    /**
	 * Default constructor for Circle.
	 */
	public Circle() {
		// No initialization required
	}
	
	/**
     * Non-default constructor for Circle.
     * Initializes the circle with a name and radius.
     * Since ShapeBase requires width and height, the radius is passed
     * to both fields (height is ignored in calculations).
     *
     * @param name   The name of the circle
     * @param radius The radius of the circle
     */
    public Circle(String name, int radius) {
        super(name, radius, radius); 
    }

    /**
     * Calculates the area of the circle using the formula:
     * area = π * r^2
     *
     * @return The calculated area of the circle as an integer
     */
    @Override
    public int calculateArea() {
        double area = Math.PI * width * width; // width stores radius
        return (int) Math.round(area);
    }
}