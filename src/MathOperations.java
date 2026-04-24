public class MathOperations {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) throws Exception {
        if (b == 0) {
            throw new Exception("Деление на ноль!");
        }
        return a / b;
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double sqrt(double a) throws Exception {
        if (a < 0) {
            throw new Exception("Квадратный корень из отрицательного числа!");
        }
        return Math.sqrt(a);
    }

    public double modulus(double a, double b) throws Exception {
        if (b == 0) {
            throw new Exception("Деление на ноль при вычислении остатка!");
        }
        return a % b;
    }
}