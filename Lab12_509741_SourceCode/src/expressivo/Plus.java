package expressivo;

/**
 * Immutable concrete variant of Expression representing addition of two expressions.
 *
 * <p><b>Abstraction Function</b>:
 *   AF(left, right) = the mathematical sum of the expressions represented by left and right.
 *
 * <p><b>Representation Invariant</b>:
 *   - left is non-null.
 *   - right is non-null.
 *   - left and right are immutable Expression objects.
 *   - Grouping is preserved: (a + b) + c is structurally different from a + (b + c).
 *
 * <p><b>Safety from Rep Exposure</b>:
 *   - The fields 'left' and 'right' are private and final.
 *   - Expression is an immutable interface, so references to left/right cannot be used
 *     to mutate the internal state.
 *   - No mutator methods exist.
 *   - Accessors return the Expression references directly, which is safe because
 *     Expression is immutable.
 *
 * @author Muhammad Abdullah Khalid (CMS ID: 509741, BESE-15B)
 */
public final class Plus implements Expression {

    /**
     * The left operand of the addition.
     */
    private final Expression left;

    /**
     * The right operand of the addition.
     */
    private final Expression right;

    /**
     * Constructs a Plus expression with the given left and right operands.
     *
     * @param left  the left operand (non-null)
     * @param right the right operand (non-null)
     * @throws NullPointerException if left or right is null
     */
    public Plus(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new NullPointerException("Plus operands must not be null");
        }
        this.left = left;
        this.right = right;
        checkRep();
    }

    /**
     * Checks the representation invariant.
     * Asserts that left and right are non-null.
     */
    private void checkRep() {
        assert left != null : "RI violated: left is null";
        assert right != null : "RI violated: right is null";
    }

    /**
     * Returns the left operand.
     *
     * @return the left operand
     */
    public Expression getLeft() {
        return left;
    }

    /**
     * Returns the right operand.
     *
     * @return the right operand
     */
    public Expression getRight() {
        return right;
    }

    /**
     * Returns a string representation of this addition.
     * The format is "(left + right)" with exactly one space around the +.
     * Recursively formats subexpressions.
     *
     * @return a fully parenthesized string representation
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " + " + right.toString() + ")";
    }

    /**
     * Compares this Plus to another object for structural equality.
     * Two Plus expressions are equal iff the other is a Plus and their
     * left and right subexpressions are structurally equal (same order).
     * Grouping matters: (3 + 4) + 5 != 3 + (4 + 5).
     *
     * @param thatObject the object to compare to
     * @return true if thatObject is a Plus with structurally equal left and right
     */
    @Override
    public boolean equals(Object thatObject) {
        if (thatObject instanceof Plus) {
            Plus that = (Plus) thatObject;
            return this.left.equals(that.left) && this.right.equals(that.right);
        }
        return false;
    }

    /**
     * Returns a hash code for this Plus consistent with equals().
     * Combines the hash codes of left and right with a prime multiplier
     * and a type discriminator (to avoid collision with Times).
     * Does NOT use instanceof.
     *
     * @return a hash code for this Plus
     */
    @Override
    public int hashCode() {
        // Use a type discriminator (e.g., 31 for Plus) to distinguish from Times
        int result = 31;
        result = 31 * result + left.hashCode();
        result = 31 * result + right.hashCode();
        return result;
    }
}