package expressivo;

/**
 * Immutable concrete variant of Expression representing multiplication of two expressions.
 *
 * <p><b>Abstraction Function</b>:
 *   AF(left, right) = the mathematical product of the expressions represented by left and right.
 *
 * <p><b>Representation Invariant</b>:
 *   - left is non-null.
 *   - right is non-null.
 *   - left and right are immutable Expression objects.
 *   - Grouping is preserved: (a * b) * c is structurally different from a * (b * c).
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
public final class Times implements Expression {

    /**
     * The left operand of the multiplication.
     */
    private final Expression left;

    /**
     * The right operand of the multiplication.
     */
    private final Expression right;

    /**
     * Constructs a Times expression with the given left and right operands.
     *
     * @param left  the left operand (non-null)
     * @param right the right operand (non-null)
     * @throws NullPointerException if left or right is null
     */
    public Times(Expression left, Expression right) {
        if (left == null || right == null) {
            throw new NullPointerException("Times operands must not be null");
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
     * Returns a string representation of this multiplication.
     * The format is "(left * right)" with exactly one space around the *.
     * Recursively formats subexpressions.
     *
     * @return a fully parenthesized string representation
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }

    /**
     * Compares this Times to another object for structural equality.
     * Two Times expressions are equal iff the other is a Times and their
     * left and right subexpressions are structurally equal (same order).
     * Grouping matters: (3 * 4) * 5 != 3 * (4 * 5).
     *
     * @param thatObject the object to compare to
     * @return true if thatObject is a Times with structurally equal left and right
     */
    @Override
    public boolean equals(Object thatObject) {
        if (thatObject instanceof Times) {
            Times that = (Times) thatObject;
            return this.left.equals(that.left) && this.right.equals(that.right);
        }
        return false;
    }

    /**
     * Returns a hash code for this Times consistent with equals().
     * Combines the hash codes of left and right with a prime multiplier
     * and a type discriminator (to avoid collision with Plus).
     * Does NOT use instanceof.
     *
     * @return a hash code for this Times
     */
    @Override
    public int hashCode() {
        // Use a type discriminator (e.g., 37 for Times) to distinguish from Plus
        int result = 37;
        result = 31 * result + left.hashCode();
        result = 31 * result + right.hashCode();
        return result;
    }
}