
package com.hitms.lab02;

/**
 * Calculates the area of a rectangle.
 */
public final class AreaCalculator {

    private AreaCalculator() {
        // Prevent object creation.
    }

    /**
     * Returns the area of a rectangle.
     *
     * @param length the length of the rectangle
     * @param width the width of the rectangle
     * @return the calculated area
     */
    public static int calculateArea(final int length, final int width) {
        final int area = length * width;
        return area;
    }

    /**
     * Main method to test the area calculation.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        final int result = calculateArea(10, 5);
        System.out.println("Area of Rectangle: " + result);
    }
}
