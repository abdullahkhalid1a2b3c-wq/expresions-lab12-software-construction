package expressivo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive JUnit 5 test suite for the Expression ADT.
 * Tests all creators/producers, toString(), equals(), and hashCode()
 * with documented input-space partitioning.
 *
 * <p><b>Input Space Partitioning</b>:
 * - Number: zero (0.0, -0.0), positive integer (1, 42), positive non-integer (1.5, 3.14),
 *   negative (allowed but stored as-is, except -0.0 normalized).
 * - Variable: single letter ("x"), multiple letters ("xy"), mixed case ("X", "xY").
 * - Plus/Times: both operands Number, both Variable, mixed, nested expressions.
 * - toString(): each variant, nested combinations.
 * - equals(): reflexive, symmetric, transitive, null, wrong type, numeric equivalence,
 *   different order, different grouping, different variant.
 * - hashCode(): consistency with equals, distinct for different expressions.
 *
 * @author Muhammad Abdullah Khalid (CMS ID: 509741, BESE-15B)
 */
public class ExpressionTest {

    // ================================================================
    // Helper factory methods for readability
    // ================================================================
    private Expression n(double v) { return Expression.num(v); }
    private Expression v(String s) { return Expression.var(s); }
    private Expression plus(Expression l, Expression r) { return Expression.plus(l, r); }
    private Expression times(Expression l, Expression r) { return Expression.times(l, r); }

    // ================================================================
    // Number Tests
    // ================================================================
    @Nested
    @DisplayName("Number Variant")
    class NumberTests {

        @Test
        @DisplayName("Number constructor normalizes -0.0 to 0.0")
        void testNumberNormalizesNegativeZero() {
            Expression zero1 = n(0.0);
            Expression zero2 = n(-0.0);
            assertEquals(zero1, zero2);
            assertEquals(zero1.hashCode(), zero2.hashCode());
        }

        @Test
        @DisplayName("Number toString formats whole numbers without decimal")
        void testNumberToStringWhole() {
            assertEquals("1", n(1).toString());
            assertEquals("42", n(42).toString());
            assertEquals("0", n(0).toString());
            assertEquals("0", n(-0.0).toString());
        }

        @Test
        @DisplayName("Number toString formats non-whole numbers with decimal")
        void testNumberToStringNonWhole() {
            assertEquals("1.5", n(1.5).toString());
            assertEquals("3.14", n(3.14).toString());
        }

        @Test
        @DisplayName("Number equals: numeric equivalence (1 == 1.000)")
        void testNumberEqualsNumericEquivalence() {
            assertEquals(n(1), n(1.0));
            assertEquals(n(1), n(1.000));
            assertEquals(n(0), n(0.0));
            assertEquals(n(0), n(-0.0));
        }

        @Test
        @DisplayName("Number equals: different values are not equal")
        void testNumberEqualsDifferentValues() {
            assertNotEquals(n(1), n(2));
            assertNotEquals(n(1.5), n(1.6));
        }

        @Test
        @DisplayName("Number hashCode consistent with equals")
        void testNumberHashCodeConsistent() {
            assertEquals(n(1).hashCode(), n(1.000).hashCode());
            assertEquals(n(0).hashCode(), n(-0.0).hashCode());
            assertEquals(n(1.5).hashCode(), n(1.5).hashCode());
        }

        @Test
        @DisplayName("Number not equal to null or other types")
        void testNumberNotEqualToNullOrOtherTypes() {
            assertNotEquals(n(1), null);
            assertNotEquals(n(1), "1");
            assertNotEquals(n(1), v("x"));
            assertNotEquals(n(1), plus(n(1), n(0)));
        }
    }

    // ================================================================
    // Variable Tests
    // ================================================================
    @Nested
    @DisplayName("Variable Variant")
    class VariableTests {

        @Test
        @DisplayName("Variable constructor accepts valid names")
        void testVariableValidNames() {
            assertDoesNotThrow(() -> v("x"));
            assertDoesNotThrow(() -> v("xy"));
            assertDoesNotThrow(() -> v("X"));
            assertDoesNotThrow(() -> v("xYz"));
        }

        @Test
        @DisplayName("Variable constructor rejects invalid names")
        void testVariableInvalidNames() {
            assertThrows(IllegalArgumentException.class, () -> v(""));
            assertThrows(IllegalArgumentException.class, () -> v("1"));
            assertThrows(IllegalArgumentException.class, () -> v("x1"));
            assertThrows(IllegalArgumentException.class, () -> v("x+y"));
            assertThrows(IllegalArgumentException.class, () -> v("x y"));
            assertThrows(IllegalArgumentException.class, () -> v(null));
        }

        @Test
        @DisplayName("Variable toString returns name")
        void testVariableToString() {
            assertEquals("x", v("x").toString());
            assertEquals("xy", v("xy").toString());
            assertEquals("X", v("X").toString());
        }

        @Test
        @DisplayName("Variable equals: case-sensitive")
        void testVariableEqualsCaseSensitive() {
            assertEquals(v("x"), v("x"));
            assertNotEquals(v("x"), v("X"));
            assertNotEquals(v("xy"), v("yx"));
        }

        @Test
        @DisplayName("Variable hashCode consistent with equals")
        void testVariableHashCodeConsistent() {
            assertEquals(v("x").hashCode(), v("x").hashCode());
            assertNotEquals(v("x").hashCode(), v("X").hashCode());
        }

        @Test
        @DisplayName("Variable not equal to null or other types")
        void testVariableNotEqualToNullOrOtherTypes() {
            assertNotEquals(v("x"), null);
            assertNotEquals(v("x"), "x");
            assertNotEquals(v("x"), n(1));
            assertNotEquals(v("x"), plus(v("x"), n(0)));
        }
    }

    // ================================================================
    // Plus Tests
    // ================================================================
    @Nested
    @DisplayName("Plus Variant")
    class PlusTests {

        @Test
        @DisplayName("Plus constructor rejects null operands")
        void testPlusNullOperands() {
            assertThrows(NullPointerException.class, () -> plus(null, n(1)));
            assertThrows(NullPointerException.class, () -> plus(n(1), null));
            assertThrows(NullPointerException.class, () -> plus(null, null));
        }

        @Test
        @DisplayName("Plus toString formats with parentheses and spaces")
        void testPlusToString() {
            assertEquals("(1 + x)", plus(n(1), v("x")).toString());
            assertEquals("(x + 1)", plus(v("x"), n(1)).toString());
            assertEquals("((1 + 2) + 3)", plus(plus(n(1), n(2)), n(3)).toString());
            assertEquals("(1 + (2 + 3))", plus(n(1), plus(n(2), n(3))).toString());
        }

        @Test
        @DisplayName("Plus equals: reflexive")
        void testPlusEqualsReflexive() {
            Expression e = plus(n(1), v("x"));
            assertEquals(e, e);
        }

        @Test
        @DisplayName("Plus equals: symmetric")
        void testPlusEqualsSymmetric() {
            Expression e1 = plus(n(1), v("x"));
            Expression e2 = plus(n(1), v("x"));
            assertTrue(e1.equals(e2) && e2.equals(e1));
        }

        @Test
        @DisplayName("Plus equals: transitive")
        void testPlusEqualsTransitive() {
            Expression e1 = plus(n(1), v("x"));
            Expression e2 = plus(n(1), v("x"));
            Expression e3 = plus(n(1), v("x"));
            assertTrue(e1.equals(e2) && e2.equals(e3) && e1.equals(e3));
        }

        @Test
        @DisplayName("Plus equals: identical structure returns true")
        void testPlusEqualsIdentical() {
            assertEquals(plus(n(1), v("x")), plus(n(1), v("x")));
            assertEquals(plus(plus(n(1), n(2)), n(3)), plus(plus(n(1), n(2)), n(3)));
        }

        @Test
        @DisplayName("Plus equals: numeric equivalence in operands")
        void testPlusEqualsNumericEquivalence() {
            assertEquals(plus(n(1), v("x")), plus(n(1.000), v("x")));
            assertEquals(plus(n(0), v("x")), plus(n(-0.0), v("x")));
        }

        @Test
        @DisplayName("Plus equals: different order returns false")
        void testPlusEqualsDifferentOrder() {
            assertNotEquals(plus(n(1), v("x")), plus(v("x"), n(1)));
        }

        @Test
        @DisplayName("Plus equals: different grouping returns false")
        void testPlusEqualsDifferentGrouping() {
            // (3 + 4) + 5  vs  3 + (4 + 5)
            Expression e1 = plus(plus(n(3), n(4)), n(5));
            Expression e2 = plus(n(3), plus(n(4), n(5)));
            assertNotEquals(e1, e2);
        }

        @Test
        @DisplayName("Plus equals: different variant returns false")
        void testPlusEqualsDifferentVariant() {
            assertNotEquals(plus(n(1), v("x")), times(n(1), v("x")));
            assertNotEquals(plus(n(1), v("x")), n(1));
            assertNotEquals(plus(n(1), v("x")), v("x"));
        }

        @Test
        @DisplayName("Plus equals: null and wrong type returns false")
        void testPlusEqualsNullAndWrongType() {
            Expression e = plus(n(1), v("x"));
            assertNotEquals(e, null);
            assertNotEquals(e, "1 + x");
            assertNotEquals(e, 42);
        }

        @Test
        @DisplayName("Plus hashCode consistent with equals")
        void testPlusHashCodeConsistent() {
            Expression e1 = plus(n(1), v("x"));
            Expression e2 = plus(n(1), v("x"));
            Expression e3 = plus(n(1.000), v("x"));
            assertEquals(e1.hashCode(), e2.hashCode());
            assertEquals(e1.hashCode(), e3.hashCode());
        }

        @Test
        @DisplayName("Plus hashCode differs for different order/grouping")
        void testPlusHashCodeDiffers() {
            Expression e1 = plus(n(1), v("x"));
            Expression e2 = plus(v("x"), n(1));
            Expression e3 = plus(plus(n(3), n(4)), n(5));
            Expression e4 = plus(n(3), plus(n(4), n(5)));
            // Note: hashCode collision is possible but unlikely with good implementation
            // We just verify they can be different
            assertNotEquals(e1.hashCode(), e2.hashCode());
            assertNotEquals(e3.hashCode(), e4.hashCode());
        }
    }

    // ================================================================
    // Times Tests
    // ================================================================
    @Nested
    @DisplayName("Times Variant")
    class TimesTests {

        @Test
        @DisplayName("Times constructor rejects null operands")
        void testTimesNullOperands() {
            assertThrows(NullPointerException.class, () -> times(null, n(1)));
            assertThrows(NullPointerException.class, () -> times(n(1), null));
            assertThrows(NullPointerException.class, () -> times(null, null));
        }

        @Test
        @DisplayName("Times toString formats with parentheses and spaces")
        void testTimesToString() {
            assertEquals("(1 * x)", times(n(1), v("x")).toString());
            assertEquals("(x * 1)", times(v("x"), n(1)).toString());
            assertEquals("((1 * 2) * 3)", times(times(n(1), n(2)), n(3)).toString());
            assertEquals("(1 * (2 * 3))", times(n(1), times(n(2), n(3))).toString());
        }

        @Test
        @DisplayName("Times equals: reflexive")
        void testTimesEqualsReflexive() {
            Expression e = times(n(1), v("x"));
            assertEquals(e, e);
        }

        @Test
        @DisplayName("Times equals: symmetric")
        void testTimesEqualsSymmetric() {
            Expression e1 = times(n(1), v("x"));
            Expression e2 = times(n(1), v("x"));
            assertTrue(e1.equals(e2) && e2.equals(e1));
        }

        @Test
        @DisplayName("Times equals: transitive")
        void testTimesEqualsTransitive() {
            Expression e1 = times(n(1), v("x"));
            Expression e2 = times(n(1), v("x"));
            Expression e3 = times(n(1), v("x"));
            assertTrue(e1.equals(e2) && e2.equals(e3) && e1.equals(e3));
        }

        @Test
        @DisplayName("Times equals: identical structure returns true")
        void testTimesEqualsIdentical() {
            assertEquals(times(n(1), v("x")), times(n(1), v("x")));
            assertEquals(times(times(n(1), n(2)), n(3)), times(times(n(1), n(2)), n(3)));
        }

        @Test
        @DisplayName("Times equals: numeric equivalence in operands")
        void testTimesEqualsNumericEquivalence() {
            assertEquals(times(n(1), v("x")), times(n(1.000), v("x")));
            assertEquals(times(n(0), v("x")), times(n(-0.0), v("x")));
        }

        @Test
        @DisplayName("Times equals: different order returns false")
        void testTimesEqualsDifferentOrder() {
            assertNotEquals(times(n(1), v("x")), times(v("x"), n(1)));
        }

        @Test
        @DisplayName("Times equals: different grouping returns false")
        void testTimesEqualsDifferentGrouping() {
            // (3 * 4) * 5  vs  3 * (4 * 5)
            Expression e1 = times(times(n(3), n(4)), n(5));
            Expression e2 = times(n(3), times(n(4), n(5)));
            assertNotEquals(e1, e2);
        }

        @Test
        @DisplayName("Times equals: different variant returns false")
        void testTimesEqualsDifferentVariant() {
            assertNotEquals(times(n(1), v("x")), plus(n(1), v("x")));
            assertNotEquals(times(n(1), v("x")), n(1));
            assertNotEquals(times(n(1), v("x")), v("x"));
        }

        @Test
        @DisplayName("Times equals: null and wrong type returns false")
        void testTimesEqualsNullAndWrongType() {
            Expression e = times(n(1), v("x"));
            assertNotEquals(e, null);
            assertNotEquals(e, "1 * x");
            assertNotEquals(e, 42);
        }

        @Test
        @DisplayName("Times hashCode consistent with equals")
        void testTimesHashCodeConsistent() {
            Expression e1 = times(n(1), v("x"));
            Expression e2 = times(n(1), v("x"));
            Expression e3 = times(n(1.000), v("x"));
            assertEquals(e1.hashCode(), e2.hashCode());
            assertEquals(e1.hashCode(), e3.hashCode());
        }

        @Test
        @DisplayName("Times hashCode differs for different order/grouping")
        void testTimesHashCodeDiffers() {
            Expression e1 = times(n(1), v("x"));
            Expression e2 = times(v("x"), n(1));
            Expression e3 = times(times(n(3), n(4)), n(5));
            Expression e4 = times(n(3), times(n(4), n(5)));
            assertNotEquals(e1.hashCode(), e2.hashCode());
            assertNotEquals(e3.hashCode(), e4.hashCode());
        }
    }

    // ================================================================
    // Cross-variant and Complex Expression Tests
    // ================================================================
    @Nested
    @DisplayName("Cross-Variant and Complex Expressions")
    class ComplexTests {

        @Test
        @DisplayName("Complex nested expression toString")
        void testComplexToString() {
            Expression e = plus(times(n(2), v("x")), times(n(3), v("y")));
            assertEquals("((2 * x) + (3 * y))", e.toString());
        }

        @Test
        @DisplayName("Complex nested expression equals")
        void testComplexEquals() {
            Expression e1 = plus(times(n(2), v("x")), times(n(3), v("y")));
            Expression e2 = plus(times(n(2), v("x")), times(n(3), v("y")));
            Expression e3 = plus(times(n(2.000), v("x")), times(n(3.000), v("y")));
            assertEquals(e1, e2);
            assertEquals(e1, e3);
        }

        @Test
        @DisplayName("Complex nested expression not equal when structure differs")
        void testComplexNotEquals() {
            Expression e1 = plus(times(n(2), v("x")), v("y"));
            Expression e2 = times(n(2), plus(v("x"), v("y")));
            assertNotEquals(e1, e2);
        }

        @Test
        @DisplayName("hashCode consistency across complex equal expressions")
        void testComplexHashCodeConsistent() {
            Expression e1 = plus(times(n(2), v("x")), times(n(3), v("y")));
            Expression e2 = plus(times(n(2.000), v("x")), times(n(3.000), v("y")));
            assertEquals(e1.hashCode(), e2.hashCode());
        }

        @Test
        @DisplayName("Expression factory methods work correctly")
        void testFactoryMethods() {
            assertTrue(Expression.num(1) instanceof Number);
            assertTrue(Expression.var("x") instanceof Variable);
            assertTrue(Expression.plus(n(1), n(2)) instanceof Plus);
            assertTrue(Expression.times(n(1), n(2)) instanceof Times);
        }
    }

    // ================================================================
    // Observational Equality Tests (from MIT 6.005 spec)
    // ================================================================
    @Nested
    @DisplayName("Observational Equality")
    class ObservationalEqualityTests {

        @Test
        @DisplayName("1 and 1.000 are observationally equal")
        void testOneAndOneThousandEqual() {
            assertEquals(n(1), n(1.000));
            assertEquals(n(1).hashCode(), n(1.000).hashCode());
        }

        @Test
        @DisplayName("0 and -0.0 are observationally equal")
        void testZeroAndNegativeZeroEqual() {
            assertEquals(n(0), n(-0.0));
            assertEquals(n(0).hashCode(), n(-0.0).hashCode());
        }

        @Test
        @DisplayName("Expressions with 1 vs 1.000 in subexpressions are equal")
        void testSubexpressionNumericEquivalence() {
            Expression e1 = plus(n(1), v("x"));
            Expression e2 = plus(n(1.000), v("x"));
            assertEquals(e1, e2);
            assertEquals(e1.hashCode(), e2.hashCode());
        }

        @Test
        @DisplayName("Grouping is preserved: (a + b) + c != a + (b + c)")
        void testGroupingPreserved() {
            Expression e1 = plus(plus(n(3), n(4)), n(5));
            Expression e2 = plus(n(3), plus(n(4), n(5)));
            assertNotEquals(e1, e2);
            assertNotEquals(e1.hashCode(), e2.hashCode());
        }

        @Test
        @DisplayName("Order is preserved: a + b != b + a")
        void testOrderPreserved() {
            Expression e1 = plus(n(1), v("x"));
            Expression e2 = plus(v("x"), n(1));
            assertNotEquals(e1, e2);
            assertNotEquals(e1.hashCode(), e2.hashCode());
        }
    }
}