package test;

import base.ShapeBase;
import shape.*;

/**
 * The Test class demonstrates polymorphic behavior for various shapes.
 * It creates multiple ShapeBase objects (Rectangle, Triangle, Circle, Oval,
 * Hexagon, Trapezoid), calculates their areas, and displays the results.
 * This class also illustrates the use of a helper method for consistent output.
 */
public class Test {

    /**
     * Helper method to display the name and calculated area of a shape.
     *
     * @param shape The ShapeBase object whose area and name will be displayed
     */
	private static void displayArea(ShapeBase shape) {
		System.out.println("This is a shape named " + shape.getName() + " with an area of " + shape.calculateArea());
	}
	
    /**
     * The main method is the entry point for the program. 
     * It initializes an array of ShapeBase objects with different shape types
     * and calls the displayArea() helper method for each shape to print its
     * name and area.
     *
     * @param args Command-line arguments (not used)
     */
	public static void main(String[] args) {
		ShapeBase[] shapes = new ShapeBase[6];

        // Initialize array with various shape instances
		shapes[0] = new Rectangle("Rectangle", 8, 5);
		shapes[1] = new Triangle("Triangle", 6, 4);
		shapes[2] = new Circle("Circle", 5);
		shapes[3] = new Oval("Oval", 6, 3);
		shapes[4] = new Hexagon("Hexagon", 4);
		shapes[5] = new Trapezoid("Trapezoid", 5, 8, 4);
			
		// Display the area for all shapes using polymorphism
		for(int x = 0; x < shapes.length; ++x) {
			displayArea(shapes[x]);
		}
	}
}