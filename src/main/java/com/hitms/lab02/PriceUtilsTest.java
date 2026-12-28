
package com.hitms.lab02;

/**
 * Tests the PriceUtils calculation methods.
 */
public final class PriceUtilsTest {

    private PriceUtilsTest() {
        // Prevent object creation.
    }

    /**
     * Runs the price calculation tests.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        final double[] prices = {100.0, 200.0, 300.0};

        System.out.println("Total Price: " + PriceUtils.total(prices));
        System.out.println("Average Price: " + PriceUtils.average(prices));
    }
}
