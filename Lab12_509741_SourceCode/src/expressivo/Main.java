package expressivo;

/**
 * Demo runner for the Expression AST.
 * Prints clear, well-labeled output demonstrating:
 * 1. AST creation (Number, Variable, Plus, Times) and recursive toString().
 * 2. Structural equality for identical groupings, numeric equivalence,
 *    and inequality for different order or grouping.
 * 3. hashCode() consistency for equal expressions and observational equality.
 *
 * @author Muhammad Abdullah Khalid (CMS ID: 509741, BESE-15B)
 */
public final class Main {

    private Main() {}

    /**
     * Runs the demo.
     *
     * @param args command-line arguments (ignored)
     */
    public static void main(String[] args) {
        System.out.println("================================================================");
        System.out.println("  Expression AST Demo - Muhammad Abdullah Khalid (CMS: 509741)");
        System.out.println("================================================================");
        System.out.println();

        // -----------------------------------------------------------------
        // 1. AST creation and recursive toString()
        // -----------------------------------------------------------------
        System.out.println("--- 1. AST Creation and toString() ---");
        System.out.println();

        Expression n1 = Expression.num(1);
        Expression n2 = Expression.num(2);
        Expression n3 = Expression.num(3);
        Expression n4 = Expression.num(4);
        Expression n5 = Expression.num(5);
        Expression x = Expression.var("x");
        Expression y = Expression.var("y");

        System.out.println("Number(1):        " + n1);
        System.out.println("Number(1.000):    " + Expression.num(1.000));
        System.out.println("Number(1.5):      " + Expression.num(1.5));
        System.out.println("Number(0):        " + Expression.num(0));
        System.out.println("Number(-0.0):     " + Expression.num(-0.0));
        System.out.println("Variable('x'):    " + x);
        System.out.println("Variable('y'):    " + y);
        System.out.println();

        Expression plus1 = Expression.plus(n1, x);
        Expression plus2 = Expression.plus(x, n1);
        Expression times1 = Expression.times(n2, y);
        Expression nestedPlus = Expression.plus(Expression.plus(n3, n4), n5);
        Expression nestedPlusDiffGrouping = Expression.plus(n3, Expression.plus(n4, n5));
        Expression complex = Expression.plus(
                Expression.times(n2, x),
                Expression.times(n3, y)
        );

        System.out.println("1 + x:                    " + plus1);
        System.out.println("x + 1:                    " + plus2);
        System.out.println("2 * y:                    " + times1);
        System.out.println("(3 + 4) + 5:              " + nestedPlus);
        System.out.println("3 + (4 + 5):              " + nestedPlusDiffGrouping);
        System.out.println("(2 * x) + (3 * y):        " + complex);
        System.out.println();

        // -----------------------------------------------------------------
        // 2. Structural equality tests
        // -----------------------------------------------------------------
        System.out.println("--- 2. Structural Equality (equals) ---");
        System.out.println();

        // Identical groupings
        Expression e1 = Expression.plus(Expression.num(1), Expression.var("x"));
        Expression e2 = Expression.plus(Expression.num(1), Expression.var("x"));
        System.out.println("e1 = 1 + x");
        System.out.println("e2 = 1 + x");
        System.out.println("e1.equals(e2):            " + e1.equals(e2) + "  (expected: true)");
        System.out.println();

        // Numeric equivalence (1 vs 1.000)
        Expression e3 = Expression.plus(Expression.num(1), Expression.var("x"));
        Expression e4 = Expression.plus(Expression.num(1.000), Expression.var("x"));
        System.out.println("e3 = 1 + x");
        System.out.println("e4 = 1.000 + x");
        System.out.println("e3.equals(e4):            " + e3.equals(e4) + "  (expected: true)");
        System.out.println();

        // Different order (1 + x vs x + 1)
        Expression e5 = Expression.plus(Expression.num(1), Expression.var("x"));
        Expression e6 = Expression.plus(Expression.var("x"), Expression.num(1));
        System.out.println("e5 = 1 + x");
        System.out.println("e6 = x + 1");
        System.out.println("e5.equals(e6):            " + e5.equals(e6) + "  (expected: false)");
        System.out.println();

        // Different grouping ((3 + 4) + 5 vs 3 + (4 + 5))
        Expression e7 = Expression.plus(Expression.plus(Expression.num(3), Expression.num(4)), Expression.num(5));
        Expression e8 = Expression.plus(Expression.num(3), Expression.plus(Expression.num(4), Expression.num(5)));
        System.out.println("e7 = (3 + 4) + 5");
        System.out.println("e8 = 3 + (4 + 5)");
        System.out.println("e7.equals(e8):            " + e7.equals(e8) + "  (expected: false)");
        System.out.println();

        // Same grouping but different structure (Times vs Plus)
        Expression e9 = Expression.times(Expression.num(2), Expression.var("x"));
        Expression e10 = Expression.plus(Expression.num(2), Expression.var("x"));
        System.out.println("e9 = 2 * x");
        System.out.println("e10 = 2 + x");
        System.out.println("e9.equals(e10):           " + e9.equals(e10) + "  (expected: false)");
        System.out.println();

        // null and wrong type
        System.out.println("e1.equals(null):          " + e1.equals(null) + "  (expected: false)");
        System.out.println("e1.equals(\"1 + x\"):      " + e1.equals("1 + x") + "  (expected: false)");
        System.out.println();

        // -----------------------------------------------------------------
        // 3. hashCode() consistency
        // -----------------------------------------------------------------
        System.out.println("--- 3. hashCode() Consistency ---");
        System.out.println();

        System.out.println("e1 (1 + x) hashCode:      " + e1.hashCode());
        System.out.println("e2 (1 + x) hashCode:      " + e2.hashCode());
        System.out.println("Equal? " + (e1.hashCode() == e2.hashCode()) + "  (expected: true)");
        System.out.println();

        System.out.println("e3 (1 + x) hashCode:      " + e3.hashCode());
        System.out.println("e4 (1.000 + x) hashCode:  " + e4.hashCode());
        System.out.println("Equal? " + (e3.hashCode() == e4.hashCode()) + "  (expected: true)");
        System.out.println();

        System.out.println("e5 (1 + x) hashCode:      " + e5.hashCode());
        System.out.println("e6 (x + 1) hashCode:      " + e6.hashCode());
        System.out.println("Equal? " + (e5.hashCode() == e6.hashCode()) + "  (expected: false - different order)");
        System.out.println();

        System.out.println("e7 ((3+4)+5) hashCode:    " + e7.hashCode());
        System.out.println("e8 (3+(4+5)) hashCode:    " + e8.hashCode());
        System.out.println("Equal? " + (e7.hashCode() == e8.hashCode()) + "  (expected: false - different grouping)");
        System.out.println();

        // Observational equality: 0 and -0.0
        Expression zero1 = Expression.num(0);
        Expression zero2 = Expression.num(-0.0);
        System.out.println("Number(0) hashCode:       " + zero1.hashCode());
        System.out.println("Number(-0.0) hashCode:    " + zero2.hashCode());
        System.out.println("Equal? " + (zero1.hashCode() == zero2.hashCode()) + "  (expected: true)");
        System.out.println();

        System.out.println("================================================================");
        System.out.println("  Demo Complete");
        System.out.println("================================================================");
    }
}