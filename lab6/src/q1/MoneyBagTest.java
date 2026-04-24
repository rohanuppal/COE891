package q1;

import junit.framework.TestCase;


public class MoneyBagTest extends TestCase {
    private Money f12CHF;
    private Money f14CHF;
    private Money f7USD;
    private Money f21USD;

    private IMoney fMB1;
    private IMoney fMB2;

    public static void main(String args[]) {
        junit.textui.TestRunner.run(MoneyBagTest.class);
    }

    protected void setUp() {
        f12CHF = new Money(12, "CHF");
        f14CHF = new Money(14, "CHF");
        f7USD = new Money(7, "USD");
        f21USD = new Money(21, "USD");

        fMB1 = MoneyBag.create(f12CHF, f7USD);
        fMB2 = MoneyBag.create(f14CHF, f21USD);
    }

    protected void tearDown() throws Exception {
        // call toString, guranteed to be only called from here.
        // this is for testing, coverage by test.
        fMB1.toString();
    }
    
    public void testMoneyEqualsSpecific() {
        Money m1 = new Money(10, "USD");
        Money m2 = new Money(10, "USD");
        Money m3 = new Money(15, "USD");
        Money m4 = new Money(10, "CHF");
        Money zero1 = new Money(0, "USD");
        Money zero2 = new Money(0, "CHF"); // Note: isZero ignores currency

        assertTrue(m1.equals(m2));
        assertFalse(m1.equals(m3));
        assertFalse(m1.equals(m4));
        assertFalse(m1.equals(zero1));
        assertFalse(m1.equals("string")); // Test against different type
        assertFalse(m1.equals(null)); // Already implicitly tested by !f12CHF.equals(null)

        assertTrue(zero1.isZero());
        assertTrue(zero2.isZero());
        assertTrue(zero1.equals(zero2)); // isZero check dominates
        assertTrue(zero1.equals(new Money(0, "USD")));
        assertFalse(zero1.equals(m1));
    }

    public void testMoneyBagEqualsSpecific() {
        MoneyBag mb_10_USD_5_CHF = (MoneyBag) MoneyBag.create(new Money(10, "USD"), new Money(5, "CHF"));
        MoneyBag mb_10_USD_5_CHF_alt = (MoneyBag) MoneyBag.create(new Money(5, "CHF"), new Money(10, "USD")); // Order shouldn't matter
        MoneyBag mb_10_USD_6_CHF = (MoneyBag) MoneyBag.create(new Money(10, "USD"), new Money(6, "CHF"));
        MoneyBag mb_10_USD = new MoneyBag(); // Create empty then add
        mb_10_USD.appendMoney(new Money(10, "USD")); // Will simplify to Money, need careful testing
        Money single_10_USD = new Money(10,"USD");

        MoneyBag zeroBag1 = new MoneyBag();
        MoneyBag zeroBag2 = (MoneyBag) MoneyBag.create(new Money(0,"USD"), new Money(0,"CHF")); // Should be zero
        Money zeroMoney = new Money(0, "EUR");


        assertTrue(mb_10_USD_5_CHF.equals(mb_10_USD_5_CHF_alt));
        assertFalse(mb_10_USD_5_CHF.equals(mb_10_USD_6_CHF));
        assertFalse(mb_10_USD_5_CHF.equals(single_10_USD));
        assertFalse(mb_10_USD_5_CHF.equals("string"));

        assertTrue(zeroBag1.isZero());
        assertTrue(zeroBag2.isZero());
        assertTrue(zeroMoney.isZero());
        assertTrue(zeroBag1.equals(zeroBag2));
        assertTrue(zeroBag1.equals(zeroMoney)); // Zero bag equals zero money
        assertTrue(zeroMoney.equals(zeroBag1)); // And vice versa
        assertFalse(zeroBag1.equals(mb_10_USD_5_CHF));

    }

    // Add a test for toString if not already asserted
    public void testMoneyBagToString() {
         // fMB1 was {[12 CHF][7 USD]}
         IMoney mb1 = MoneyBag.create(new Money(12, "CHF"), new Money(7, "USD"));
         // Note: Order inside the bag isn't guaranteed, depends on Vector add order.
         // Let's assume appendMoney adds deterministically for the test
         // If not, we need a more robust check (e.g., contains both parts)
         // A safer check might be:
         String actual = mb1.toString(); // e.g., "{[12 CHF][7 USD]}" or "{[7 USD][12 CHF]}"
         assertTrue(actual.contains("[12 CHF]"));
         assertTrue(actual.contains("[7 USD]"));
         assertEquals('{', actual.charAt(0));
         assertEquals('}', actual.charAt(actual.length()-1));
    }
    
    // old ones

    public void testBagMultiply() {
        // {[12 CHF][7 USD]} *2 == {[24 CHF][14 USD]}
        IMoney expected = MoneyBag.create(new Money(24, "CHF"), new Money(14, "USD"));
        assertEquals(expected, fMB1.multiply(2));
        assertEquals(fMB1, fMB1.multiply(1));
        assertTrue(fMB1.multiply(0).isZero());
    }

    public void testBagNegate() {
        // {[12 CHF][7 USD]} negate == {[-12 CHF][-7 USD]}
        IMoney expected = MoneyBag.create(new Money(-12, "CHF"), new Money(-7, "USD"));
        assertEquals(expected, fMB1.negate());
    }

    public void testBagSimpleAdd() {
        // {[12 CHF][7 USD]} + [14 CHF] == {[26 CHF][7 USD]}
        IMoney expected = MoneyBag.create(new Money(26, "CHF"), new Money(7, "USD"));
        assertEquals(expected, fMB1.add(f14CHF));
    }

    public void testBagSubtract() {
        // {[12 CHF][7 USD]} - {[14 CHF][21 USD] == {[-2 CHF][-14 USD]}
        IMoney expected = MoneyBag.create(new Money(-2, "CHF"), new Money(-14, "USD"));
        assertEquals(expected, fMB1.subtract(fMB2));
    }

    public void testBagSumAdd() {
        // {[12 CHF][7 USD]} + {[14 CHF][21 USD]} == {[26 CHF][28 USD]}
        IMoney expected = MoneyBag.create(new Money(26, "CHF"), new Money(28, "USD"));
        assertEquals(expected, fMB1.add(fMB2));
    }

    public void testIsZero() {
        assertTrue(fMB1.subtract(fMB1).isZero());
        assertTrue(MoneyBag.create(new Money(0, "CHF"), new Money(0, "USD")).isZero());
    }

    public void testMixedSimpleAdd() {
        // [12 CHF] + [7 USD] == {[12 CHF][7 USD]}
        IMoney expected = MoneyBag.create(f12CHF, f7USD);
        assertEquals(expected, f12CHF.add(f7USD));
    }

    public void testBagNotEquals() {
        IMoney bag = MoneyBag.create(f12CHF, f7USD);
        assertFalse(bag.equals(new Money(12, "DEM").add(f7USD)));
    }

    public void testMoneyBagEquals() {
        assertTrue(!fMB1.equals(null));

        assertEquals(fMB1, fMB1);
        IMoney equal = MoneyBag.create(new Money(12, "CHF"), new Money(7, "USD"));
        assertTrue(fMB1.equals(equal));
        assertTrue(!fMB1.equals(f12CHF));
        assertTrue(!f12CHF.equals(fMB1));
        assertTrue(!fMB1.equals(fMB2));
    }

    public void testMoneyBagHash() {
        IMoney equal = MoneyBag.create(new Money(12, "CHF"), new Money(7, "USD"));
        assertEquals(fMB1.hashCode(), equal.hashCode());
    }

    public void testMoneyEquals() {
        assertTrue(!f12CHF.equals(null));
        Money equalMoney = new Money(12, "CHF");
        assertEquals(f12CHF, f12CHF);
        assertEquals(f12CHF, equalMoney);
        assertEquals(f12CHF.hashCode(), equalMoney.hashCode());
        assertTrue(!f12CHF.equals(f14CHF));
    }

    public void testMoneyHash() {
        assertTrue(!f12CHF.equals(null));
        Money equal = new Money(12, "CHF");
        assertEquals(f12CHF.hashCode(), equal.hashCode());
    }

    public void testSimplify() {
        IMoney money = MoneyBag.create(new Money(26, "CHF"), new Money(28, "CHF"));
        assertEquals(new Money(54, "CHF"), money);
    }

    public void testNormalize2() {
        // {[12 CHF][7 USD]} - [12 CHF] == [7 USD]
        Money expected = new Money(7, "USD");
        assertEquals(expected, fMB1.subtract(f12CHF));
    }

    public void testNormalize3() {
        // {[12 CHF][7 USD]} - {[12 CHF][3 USD]} == [4 USD]
        IMoney ms1 = MoneyBag.create(new Money(12, "CHF"), new Money(3, "USD"));
        Money expected = new Money(4, "USD");
        assertEquals(expected, fMB1.subtract(ms1));
    }

    public void testNormalize4() {
        // [12 CHF] - {[12 CHF][3 USD]} == [-3 USD]
        IMoney ms1 = MoneyBag.create(new Money(12, "CHF"), new Money(3, "USD"));
        Money expected = new Money(-3, "USD");
        assertEquals(expected, f12CHF.subtract(ms1));
    }

    public void testPrint() {
        assertEquals("[12 CHF]", f12CHF.toString());
    }

    public void testSimpleAdd() {
        // [12 CHF] + [14 CHF] == [26 CHF]
        Money expected = new Money(26, "CHF");
        assertEquals(expected, f12CHF.add(f14CHF));
    }

    public void testSimpleBagAdd() {
        // [14 CHF] + {[12 CHF][7 USD]} == {[26 CHF][7 USD]}
        IMoney expected = MoneyBag.create(new Money(26, "CHF"), new Money(7, "USD"));
        assertEquals(expected, f14CHF.add(fMB1));
    }

    public void testSimpleMultiply() {
        // [14 CHF] *2 == [28 CHF]
        Money expected = new Money(28, "CHF");
        assertEquals(expected, f14CHF.multiply(2));
    }

    public void testSimpleNegate() {
        // [14 CHF] negate == [-14 CHF]
        Money expected = new Money(-14, "CHF");
        assertEquals(expected, f14CHF.negate());
    }

    public void testSimpleSubtract() {
        // [14 CHF] - [12 CHF] == [2 CHF]
        Money expected = new Money(2, "CHF");
        assertEquals(expected, f14CHF.subtract(f12CHF));
    }
    
    //added tests
    
    public void testHashCodeNotZeroMoneyBag() {
        IMoney bag = MoneyBag.create(new Money(12, "CHF"), new Money(7, "USD"));
        assertTrue(bag.hashCode() != 0);
    }
    
    public void testHashCodeDifferentBags() {
        IMoney bag1 = MoneyBag.create(new Money(12, "CHF"), new Money(7, "USD"));
        IMoney bag2 = MoneyBag.create(new Money(12, "CHF"), new Money(8, "USD"));
        assertFalse(bag1.hashCode() == bag2.hashCode());
    }
    
    public void testEqualsStrictCheck() {
        IMoney bag1 = MoneyBag.create(new Money(12, "CHF"), new Money(7, "USD"));
        IMoney bag2 = MoneyBag.create(new Money(12, "CHF"), new Money(8, "USD"));
        assertFalse(bag1.equals(bag2));
    }
    
}