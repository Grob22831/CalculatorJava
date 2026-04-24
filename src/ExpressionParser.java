public class ExpressionParser {

    public Expression parse(String input) throws Exception {
        String[] parts = input.trim().split("\\s+");
        // Бинарные операции
        if (parts.length != 3) {
            throw new Exception("Неверный формат. Используйте: число операция число");
        }

        double operand1 = parseDouble(parts[0]);
        String opSymbol = parts[1];
        double operand2 = parseDouble(parts[2]);

        Operation operation = Operation.fromSymbol(opSymbol);
        if (operation == null) {
            throw new Exception("Неизвестная операция: " + opSymbol);
        }

        return new Expression(operand1, operand2, operation);
    }

    private double parseDouble(String str) throws Exception {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            throw new Exception("Неверное число: " + str);
        }
    }
}