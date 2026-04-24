public class Expression {
    private double operand1;
    private double operand2;
    private Operation operation;

    public Expression(double operand1, double operand2, Operation operation) {
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.operation = operation;
    }

    public Expression(double operand1, Operation operation) {
        this(operand1, 0, operation);
    }

    public double getOperand1() {
        return operand1;
    }

    public double getOperand2() {
        return operand2;
    }

    public Operation getOperation() {
        return operation;
    }
}