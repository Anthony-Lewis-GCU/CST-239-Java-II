package shape;

import base.ShapeBase;

/**
 * The Rectangle class represents a rectangle shape.
 * It extends the ShapeBase class and provides a specific
 * implementation for calculating the area of a rectangle.
 */
public class Rectangle extends ShapeBase {

    /**
	 * Default constructor for Rectangle.
	 */
	public Rectangle() {
		// No initialization required
	}
	
	/**
     * Non-default constructor for Rectangle.
     * Initializes the rectangle with a name, width, and height.
     *
     * @param name   The name of the rectangle
     * @param width  The width of the rectangle
     * @param height The height of the rectangle
     */
	public Rectangle(String name, int width, int height) {
		super(name, width, height);
	}
	
    /**
     * Calculates the area of the rectangle using the formula:
     * area = width * height
     *
     * @return The calculated area of the rectangle as an integer
     */
	@Override
	public int calculateArea() {
		return width * height;
	}
}