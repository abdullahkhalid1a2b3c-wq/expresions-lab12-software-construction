package expressivo;

/**
 * Immutable, recursive abstract syntax tree (AST) for arithmetic expressions
 * consisting of non-negative numbers, variables, addition, and multiplication.
 *
 * <p><b>Datatype Definition</b>
 * <pre>
 * Expression = Number(value: double)
 *            + Variable(name: String)
 *            + Plus(left: Expression, right: Expression)
 *            + Times(left: Expression, right: Expression)
 * </pre>
 *
 * <p><b>Abstraction Function</b> (for the ADT as a whole):
 * Each Expression object represents a mathematical expression:
 * - Number(v) represents the constant value v (with -0.0 normalized to 0.0).
 * - Variable(n) represents the variable named n (non-empty, case-sensitive letters only).
 * - Plus(l, r) represents the sum of the expressions represented by l and r.
 * - Times(l, r) represents the product of the expressions represented by l and r.
 *
 * <p><b>Representation Invariant</b>:
 * - All concrete variants are immutable: all fields are final and private.
 * - Number.value is a double with -0.0 normalized to 0.0.
 * - Variable.name matches regex [A-Za-z]+ (non-empty, letters only).
 * - Plus.left and Plus.right are non-null Expression objects.
 * - Times.left and Times.right are non-null Expression objects.
 * - No concrete syntax (whitespace, parentheses) is stored in the AST.
 *
 * <p><b>Safety from Rep Exposure</b>:
 * All fields are private and final. All accessor methods return primitive types
 * or immutable objects (String, Expression). No mutator methods exist.
 * The Expression type is an interface with no accessible mutable state.
 *
 * @author Muhammad Abdullah Khalid (CMS ID: 509741, BESE-15B)
 */
public interface Expression {

    /**
     * Returns a string representation of this expression.
     * The format is fully parenthesized with single spaces around operators:
     * - Number: formatted as a whole number if integral (e.g., "1"), otherwise with decimal point (e.g., "1.5").
     *           -0.0 is normalized to 0.0 and prints as "0".
     * - Variable: the variable name (e.g., "x").
     * - Plus: "(left + right)" with exactly one space around the +.
     * - Times: "(left * right)" with exactly one space around the *.
     *
     * @return a fully parenthesized string representation of this expression
     */
    @Override
    String toString();

    /**
     * Compares this expression to another object for structural equality.
     * Two expressions are structurally equal iff:
     * - They are the same variant (both Number, both Variable, both Plus, or both Times).
     * - For Number: their values are equal using Double.compare (after -0.0 normalization),
     *   so 1 and 1.000 are equal, and 0 and 0.0 are equal.
     * - For Variable: their names are exactly equal (case-sensitive).
     * - For Plus/Times: their left and right subexpressions are structurally equal
     *   (same order; grouping matters: (3 + 4) + 5 != 3 + (4 + 5)).
     *
     * @param thatObject the object to compare to
     * @return true if thatObject is an Expression structurally equal to this one
     */
    @Override
    boolean equals(Object thatObject);

    /**
     * Returns a hash code for this expression consistent with equals().
     * Equal expressions have equal hash codes. The hash code is computed
     * recursively from the variant type and the hash codes of subexpressions
     * (for Plus and Times) or the value/name (for Number and Variable).
     * Does NOT use instanceof.
     *
     * @return a hash code for this expression
     */
    @Override
    int hashCode();

    // ---- Static factory methods ----

    /**
     * Creates a Number expression from a double value.
     * Normalizes -0.0 to 0.0.
     *
     * @param value the numeric value (must be non-negative; negative values are allowed but will be stored as-is)
     * @return a Number expression representing value
     */
    static Expression num(double value) {
        return new Number(value);
    }

    /**
     * Creates a Variable expression from a name.
     *
     * @param name the variable name (must match [A-Za-z]+, non-empty)
     * @return a Variable expression representing name
     * @throws IllegalArgumentException if name is null, empty, or contains non-letter characters
     */
    static Expression var(String name) {
        return new Variable(name);
    }

    /**
     * Creates a Plus expression (addition).
     *
     * @param left  the left operand (non-null)
     * @param right the right operand (non-null)
     * @return a Plus expression representing left + right
     * @throws NullPointerException if left or right is null
     */
    static Expression plus(Expression left, Expression right) {
        return new Plus(left, right);
    }

    /**
     * Creates a Times expression (multiplication).
     *
     * @param left  the left operand (non-null)
     * @param right the right operand (non-null)
     * @return a Times expression representing left * right
     * @throws NullPointerException if left or right is null
     */
    static Expression times(Expression left, Expression right) {
        return new Times(left, right);
    }
}