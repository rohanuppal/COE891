package q1;
import junit.framework.TestCase;

/**
 * This is a trivial test which only tests the Money class.
 * If you modify the MoneyBag class, and run Clover with optimization, this test will not be run.
 */
public class MoneyTest extends TestCase {

    /*
     * Tests basic construction and getters.
     * Covers constructor, amount(), and currency().
     */
    public void testConstructorAndAccessors() {
        Money tenEuro = new Money(10, "EURO");
        assertEquals(10, tenEuro.amount());
        assertEquals("EURO", tenEuro.currency());
    }

    /*
     * Tests addition of two Money objects with the same currency.
     * Covers add(), addMoney(), and currency-matching branch.
     */
    public void testAddSameCurrency() {
        Money m1 = new Money(10, "CHF");
        Money m2 = new Money(5, "CHF");
        Money result = (Money) m1.add(m2);
        assertEquals(15, result.amount());
        assertEquals("CHF", result.currency());
    }

    /*
     * Tests addition of two Money objects with different currencies.
     * Covers creation of a MoneyBag via addMoney().
     */
    public void testAddDifferentCurrency() {
        Money chf = new Money(10, "CHF");
        Money usd = new Money(5, "USD");
        IMoney result = chf.add(usd);
        assertTrue(result instanceof MoneyBag);
    }

    /*
     * Tests addition of Money to a MoneyBag.
     * Covers addMoneyBag() delegation logic.
     */
    public void testAddMoneyToMoneyBag() {
        Money chf = new Money(10, "CHF");
        IMoney bag = MoneyBag.create(new Money(5, "USD"), chf);
        IMoney result = chf.add(bag);
        assertFalse(result.isZero());
    }

    /*
     * Tests multiplication of Money.
     * Covers multiply() method.
     */
    public void testMultiply() {
        Money m = new Money(7, "USD");
        Money result = (Money) m.multiply(3);
        assertEquals(21, result.amount());
        assertEquals("USD", result.currency());
    }

    /*
     * Tests negation of Money.
     * Covers negate() method.
     */
    public void testNegate() {
        Money m = new Money(7, "USD");
        Money result = (Money) m.negate();
        assertEquals(-7, result.amount());
        assertEquals("USD", result.currency());
    }

    /*
     * Tests subtraction of Money values.
     * Covers subtract() and negate() interaction.
     */
    public void testSubtract() {
        Money m1 = new Money(10, "CHF");
        Money m2 = new Money(4, "CHF");
        Money result = (Money) m1.subtract(m2);
        assertEquals(6, result.amount());
    }

    /*
     * Tests equality between two equal Money objects.
     * Covers equals() for matching currency and amount.
     */
    public void testEqualsSameMoney() {
        Money m1 = new Money(10, "CHF");
        Money m2 = new Money(10, "CHF");
        assertTrue(m1.equals(m2));
    }

    /*
     * Tests inequality for different Money values.
     * Covers equals() returning false.
     */
    public void testNotEqualsDifferentMoney() {
        Money m1 = new Money(10, "CHF");
        Money m2 = new Money(5, "CHF");
        assertFalse(m1.equals(m2));
    }

    /*
     * Tests zero-value equality across IMoney types.
     * Covers equals() special case when Money is zero.
     */
    public void testZeroEqualsIMoney() {
        Money zero = new Money(0, "CHF");
        IMoney zeroBag = MoneyBag.create(new Money(0, "USD"), new Money(0, "CHF"));
        assertTrue(zero.equals(zeroBag));
    }

    /*
     * Tests equals() with null and non-money objects.
     * Covers defensive equals() fall-through.
     */
    public void testEqualsWithNullAndOtherObject() {
        Money m = new Money(10, "CHF");
        assertFalse(m.equals(null));
        assertFalse(m.equals("not money"));
    }

    /*
     * Tests hashCode consistency for equal Money objects.
     * Covers hashCode().
     */
    public void testHashCode() {
        Money m1 = new Money(10, "CHF");
        Money m2 = new Money(10, "CHF");
        assertEquals(m1.hashCode(), m2.hashCode());
    }

    /*
     * Tests string representation of Money.
     * Covers toString().
     */
    public void testToString() {
        Money m = new Money(12, "CHF");
        assertEquals("[12 CHF]", m.toString());
    }

    /*
     * Tests appendTo() method interaction with MoneyBag.
     * Covers appendTo() delegation logic.
     */
    public void testAppendToMoneyBag() {
        Money m = new Money(5, "CHF");
        MoneyBag bag = new MoneyBag();
        m.appendTo(bag);
        assertFalse(bag.isZero());
    }
    
    //added tests
    
    public void testAddDetectsWrongOperation() {
        Money m1 = new Money(10, "CHF");
        Money m2 = new Money(5, "CHF");
        Money result = (Money) m1.add(m2);
        assertEquals(15, result.amount()); // kills + → -
    }
    
    public void testHashCodeNotZero() {
        Money m = new Money(10, "CHF");
        assertTrue(m.hashCode() != 0);
    }
}

