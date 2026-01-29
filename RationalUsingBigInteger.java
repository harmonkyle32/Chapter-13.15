import java.math.BigInteger;

public class RationalUsingBigInteger extends Number implements Comparable<RationalUsingBigInteger> {
    private BigInteger numerator = BigInteger.ZERO;
    private BigInteger denominator = BigInteger.ONE;

    public RationalUsingBigInteger() {
        this(BigInteger.ZERO, BigInteger.ONE);
    }

    public RationalUsingBigInteger(BigInteger numerator, BigInteger denominator) {
        if (denominator.equals(BigInteger.ZERO)) {
            throw new ArithmeticException("Denominator cannot be zero.");
        }

        BigInteger gcd = numerator.gcd(denominator);
        BigInteger sign = denominator.compareTo(BigInteger.ZERO) > 0 ? BigInteger.ONE : BigInteger.valueOf(-1);

        this.numerator = sign.multiply(numerator).divide(gcd);
        this.denominator = denominator.abs().divide(gcd);
    }

    public BigInteger getNumerator() {
        return numerator;
    }

    public BigInteger getDenominator() {
        return denominator;
    }

    public RationalUsingBigInteger add(RationalUsingBigInteger second) {
        BigInteger n = numerator.multiply(second.getDenominator())
                          .add(denominator.multiply(second.getNumerator()));
        BigInteger d = denominator.multiply(second.getDenominator());
        return new RationalUsingBigInteger(n, d);
    }

    public RationalUsingBigInteger subtract(RationalUsingBigInteger second) {
        BigInteger n = numerator.multiply(second.getDenominator())
                          .subtract(denominator.multiply(second.getNumerator()));
        BigInteger d = denominator.multiply(second.getDenominator());
        return new RationalUsingBigInteger(n, d);
    }

    public RationalUsingBigInteger multiply(RationalUsingBigInteger second) {
        BigInteger n = numerator.multiply(second.getNumerator());
        BigInteger d = denominator.multiply(second.getDenominator());
        return new RationalUsingBigInteger(n, d);
    }

    public RationalUsingBigInteger divide(RationalUsingBigInteger second) {
        if (second.getNumerator().equals(BigInteger.ZERO)) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        BigInteger n = numerator.multiply(second.getDenominator());
        BigInteger d = denominator.multiply(second.getNumerator());
        return new RationalUsingBigInteger(n, d);
    }

    @Override
    public String toString() {
        if (denominator.equals(BigInteger.ONE)) {
            return numerator.toString();
        } else {
            return numerator + "/" + denominator;
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof RationalUsingBigInteger) {
            RationalUsingBigInteger r = (RationalUsingBigInteger) other;
            return this.subtract(r).getNumerator().equals(BigInteger.ZERO);
        }
        return false;
    }

    @Override
    public int compareTo(RationalUsingBigInteger o) {
        BigInteger left = this.numerator.multiply(o.getDenominator());
        BigInteger right = this.denominator.multiply(o.getNumerator());
        return left.compareTo(right);
    }

    @Override
    public double doubleValue() {
        return numerator.doubleValue() / denominator.doubleValue();
    }

    @Override
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override
    public int intValue() {
        return (int) doubleValue();
    }

    @Override
    public long longValue() {
        return (long) doubleValue();
    }
}
