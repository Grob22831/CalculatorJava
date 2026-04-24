import java.math.BigInteger;

public class CalcBack {

    public BigInteger add(BigInteger a, BigInteger b) {
        return a.add(b);
    }

    public BigInteger subtract(BigInteger a, BigInteger b) {
        return a.subtract(b);
    }

    public BigInteger multiply(BigInteger a, BigInteger b) {
        return a.multiply(b);
    }

    public BigInteger divide(BigInteger a, BigInteger b) throws Exception {
        if (b.equals(BigInteger.ZERO)) {
            throw new Exception("Деление на ноль!");
        }
        return a.divide(b);
    }

    public BigInteger and(BigInteger a, BigInteger b) {
        return a.and(b);
    }

    public BigInteger or(BigInteger a, BigInteger b) {
        return a.or(b);
    }

    public BigInteger xor(BigInteger a, BigInteger b) {
        return a.xor(b);
    }

    public BigInteger not(BigInteger a) {
        return a.not();
    }

    public BigInteger shiftLeft(BigInteger a, int n) {
        return a.shiftLeft(n);
    }

    public BigInteger shiftRight(BigInteger a, int n) {
        return a.shiftRight(n);
    }

    public BigInteger mod(BigInteger a, BigInteger b) throws Exception {
        if (b.equals(BigInteger.ZERO)) {
            throw new Exception("MOD на ноль!");
        }
        return a.mod(b);
    }

    public BigInteger sqrt(BigInteger a) throws Exception {
        if (a.compareTo(BigInteger.ZERO) < 0) {
            throw new Exception("Квадратный корень из отрицательного числа!");
        }

        BigInteger low = BigInteger.ZERO;
        BigInteger high = a;
        BigInteger mid;

        while (low.compareTo(high) <= 0) {
            mid = low.add(high).divide(BigInteger.valueOf(2));
            BigInteger square = mid.multiply(mid);

            if (square.compareTo(a) == 0) {
                return mid;
            } else if (square.compareTo(a) < 0) {
                low = mid.add(BigInteger.ONE);
            } else {
                high = mid.subtract(BigInteger.ONE);
            }
        }
        return high;
    }
}