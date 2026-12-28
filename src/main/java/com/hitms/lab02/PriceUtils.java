
package com.hitms.lab02;

/**
 * Provides utility methods for calculating item prices.
 */
public final class PriceUtils {

    private PriceUtils() {
        // Prevent object creation.
    }

    /**
     * Returns the sum of a list of item prices.
     *
     * @param prices the item prices
     * @return the total of all prices
     */
    public static double total(final double[] prices) {
        double sum = 0;

        for (final double price : prices) {
            sum += price; // Accumulate the running total.
        }

        return sum;
    }

    /**
     * Returns the average of a list of item prices.
     *
     * @param prices the item prices
     * @return the mean price
     */
    public static double average(final double[] prices) {
        return total(prices) / prices.length;
    }
}
