package shape;

import base.ShapeBase;

/**
 * The Triangle class represents a triangle shape.
 * It extends the ShapeBase class and provides a specific
 * implementation for calculating the area of a triangle.
 */
public class Triangle extends ShapeBase {

    /**
	 * Default constructor for Triangle.
	 */
	public Triangle() {
		// No initialization required
	}
	
	/**
     * Non-default constructor for Triangle.
     * Initializes the triangle with a name, width (base), and height.
     *
     * @param name   The name of the triangle
     * @param width  The base width of the triangle
     * @param height The height of the triangle
     */
	public Triangle(String name, int width, int height) {
		super(name, width, height);
	}
	
    /**
     * Calculates the area of the triangle using the formula:
     * area = (base * height) / 2
     *
     * @return The calculated area of the triangle as an integer
     */
	@Override
	public int calculateArea() {
		return width * height / 2;
	}
}