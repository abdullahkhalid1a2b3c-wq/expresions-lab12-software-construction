package expressivo;

/**
 * Immutable concrete variant of Expression representing a variable.
 *
 * <p><b>Abstraction Function</b>:
 *   AF(name) = the mathematical variable named 'name'.
 *
 * <p><b>Representation Invariant</b>:
 *   - name is non-null.
 *   - name matches the regex [A-Za-z]+ (one or more ASCII letters only).
 *   - name is case-sensitive: "x" and "X" are different variables.
 *
 * <p><b>Safety from Rep Exposure</b>:
 *   - The field 'name' is private and final.
 *   - String is immutable, so returning it directly is safe.
 *   - No mutator methods exist.
 *
 * @author Muhammad Abdullah Khalid (CMS ID: 509741, BESE-15B)
 */
public final class Variable implements Expression {

    /**
     * The variable name. Matches [A-Za-z]+.
     */
    private final String name;

    /**
     * Constructs a Variable with the given name.
     *
     * @param name the variable name (must match [A-Za-z]+, non-empty)
     * @throws IllegalArgumentException if name is null, empty, or contains non-letter characters
     */
    public Variable(String name) {
        if (name == null || name.isEmpty() || !name.matches("[A-Za-z]+")) {
            throw new IllegalArgumentException("Variable name must be non-empty and contain only letters [A-Za-z]+");
        }
        this.name = name;
        checkRep();
    }

    /**
     * Checks the representation invariant.
     * Asserts that name is non-null, non-empty, and matches [A-Za-z]+.
     */
    private void checkRep() {
        assert name != null : "RI violated: name is null";
        assert !name.isEmpty() : "RI violated: name is empty";
        assert name.matches("[A-Za-z]+") : "RI violated: name contains non-letter characters";
    }

    /**
     * Returns the variable name.
     *
     * @return the name of this variable
     */
    public String getName() {
        return name;
    }

    /**
     * Returns a string representation of this variable.
     * The format is just the variable name (e.g., "x").
     *
     * @return the variable name
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * Compares this Variable to another object for structural equality.
     * Two Variables are equal iff the other is a Variable and their names
     * are exactly equal (case-sensitive).
     *
     * @param thatObject the object to compare to
     * @return true if thatObject is a Variable with the same name
     */
    @Override
    public boolean equals(Object thatObject) {
        if (thatObject instanceof Variable) {
            Variable that = (Variable) thatObject;
            return this.name.equals(that.name);
        }
        return false;
    }

    /**
     * Returns a hash code for this Variable consistent with equals().
     * Based on the variable name's hash code.
     *
     * @return a hash code for this Variable
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}