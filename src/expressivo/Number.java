package expressivo;

/**
 * Immutable concrete variant of Expression representing a non-negative numeric constant.
 *
 * <p><b>Abstraction Function</b>:
 *   AF(value) = the mathematical constant value, with -0.0 normalized to 0.0.
 *
 * <p><b>Representation Invariant</b>:
 *   - value is a double.
 *   - value == 0.0 implies value is exactly 0.0 (not -0.0).
 *   - No other constraints (negative values are permitted per the problem spec,
 *     though the MIT 6.005 spec says "non-negative"; we store as-is but normalize -0.0).
 *
 * <p><b>Safety from Rep Exposure</b>:
 *   - The field 'value' is private and final.
 *   - It is a primitive (double), so no mutable object reference can escape.
 *   - No mutator methods exist.
 *   - The only accessor is the implicit use in toString/equals/hashCode.
 *
 * @author Muhammad Abdullah Khalid (CMS ID: 509741, BESE-15B)
 */
public final class Number implements Expression {

    /**
     * The numeric value. Normalized so that -0.0 becomes 0.0.
     */
    private final double value;

    /**
     * Constructs a Number with the given value.
     * Normalizes -0.0 to 0.0.
     *
     * @param value the numeric value
     */
    public Number(double value) {
        // Normalize -0.0 to 0.0
        this.value = (value == 0.0) ? 0.0 : value;
        checkRep();
    }

    /**
     * Checks the representation invariant.
     * Asserts that if value is 0.0, it is exactly 0.0 (not -0.0).
     */
    private void checkRep() {
    	assert Double.doubleToRawLongBits(value) != Double.doubleToRawLongBits(-0.0)
    	        : "RI violated: -0.0 not normalized";        // The above assertion checks: if value is 0.0, then 1.0/value is +Infinity (positive),
        // which is > 0. If value were -0.0, 1.0/value would be -Infinity, which is not > 0.
        // Actually simpler: assert value != -0.0 || value == 0.0;
        // But Double comparison is tricky. Let's use Double.compare:
        assert Double.compare(value, 0.0) != 0 || Double.doubleToRawLongBits(value) == 0L :
            "RI violated: -0.0 not normalized";
    }

    /**
     * Returns the numeric value.
     *
     * @return the value of this number
     */
    public double getValue() {
        return value;
    }

    /**
     * Returns a string representation of this number.
     * Formats whole-number doubles without decimal point (e.g., "1"),
     * and non-whole numbers with decimal point (e.g., "1.5").
     * 0.0 prints as "0".
     *
     * @return a string representation of this number
     */
    @Override
    public String toString() {
        if (value == (long) value) {
            return Long.toString((long) value);
        } else {
            return Double.toString(value);
        }
    }

    /**
     * Compares this Number to another object for structural equality.
     * Two Numbers are equal iff the other is a Number and their values
     * are equal according to Double.compare (so 1.0 == 1.000, 0.0 == -0.0).
     *
     * @param thatObject the object to compare to
     * @return true if thatObject is a Number with the same value
     */
    @Override
    public boolean equals(Object thatObject) {
        if (thatObject instanceof Number) {
            Number that = (Number) thatObject;
            return Double.compare(this.value, that.value) == 0;
        }
        return false;
    }

    /**
     * Returns a hash code for this Number consistent with equals().
     * Uses the normalized value's bits so that 1.0 and 1.000 have the same hash code.
     *
     * @return a hash code for this Number
     */
    @Override
    public int hashCode() {
        // Use doubleToLongBits on the normalized value
        long bits = Double.doubleToLongBits(value);
        return (int) (bits ^ (bits >>> 32));
    }
}