package shape;

import base.ShapeBase;

/**
 * The Hexagon class represents a regular hexagon shape.
 * It extends the ShapeBase class and provides a specific
 * implementation for calculating the area of a hexagon.
 */
public class Hexagon extends ShapeBase {

    /**
	 * Default constructor for Hexagon.
	 */
	public Hexagon() {
		// No initialization required
	}
	
	/**
     * Non-default constructor for Hexagon.
     * Initializes the hexagon with a name and side length.
     * Since ShapeBase requires width and height, the side length is
     * passed to both fields (height is ignored in calculations).
     *
     * @param name The name of the hexagon
     * @param side The side length of the hexagon
     */
    public Hexagon(String name, int side) {
        super(name, side, side);
    }

    /**
     * Calculates the area of a regular hexagon using the formula:
     * area = (3 * sqrt(3) / 2) * s^2, where s = width (side length)
     *
     * @return The calculated area of the hexagon as an integer
     */
    @Override
    public int calculateArea() {
        double area = (3 * Math.sqrt(3) / 2) * width * width; // width stores side
        return (int) Math.round(area);
    }
}