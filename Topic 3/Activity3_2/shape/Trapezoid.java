package shape;

import base.ShapeBase;

/**
 * The Trapezoid class represents a trapezoid shape.
 * It extends the ShapeBase class and provides a specific
 * implementation for calculating the area of a trapezoid.
 */
public class Trapezoid extends ShapeBase {

    /** Extra member to store the bottom base of the trapezoid */
    protected int bottomWidth;
    
    /**
	 * Default constructor for Trapezoid.
	 */
	public Trapezoid() {
		// No initialization required
	}

    /**
     * Non-default constructor for Trapezoid.
     * Initializes the trapezoid with a name, top base, bottom base, and height.
     *
     * @param name        The name of the trapezoid
     * @param topWidth    The top base of the trapezoid (stored in width)
     * @param bottomWidth The bottom base of the trapezoid
     * @param height      The height of the trapezoid
     */
    public Trapezoid(String name, int topWidth, int bottomWidth, int height) {
        super(name, topWidth, height);
        this.bottomWidth = bottomWidth; // store bottom base separately
    }

    /**
     * Calculates the area of the trapezoid using the formula:
     * area = ((top base + bottom base) / 2) * height
     *
     * @return The calculated area of the trapezoid as an integer
     */
    @Override
    public int calculateArea() {
        double area = ((width + bottomWidth) / 2.0) * height;
        return (int) Math.round(area);
    }
}