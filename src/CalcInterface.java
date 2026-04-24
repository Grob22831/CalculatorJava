import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigInteger;




public class CalcInterface extends JFrame {
    private JTextField displayField;
    private JTextField decField, hexField, binField, octField;
    private CalcBack calculator;
    private StringBuilder currentInput;
    private String currentBase;
    private BigInteger currentValue;
    private Operation lastOperation;
    private boolean isNewInput;
    private JPanel buttonsPanel;

    public CalcInterface() {
        calculator = new CalcBack();
        currentInput = new StringBuilder();
        currentBase = "DEC";
        currentValue = BigInteger.ZERO;
        lastOperation = Operation.NONE;
        isNewInput = true;

        setTitle("Калькилутор v0.00000228 Extended");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
    }

    private int getRadix() {
        switch (currentBase) {
            case "DEC": return 10;
            case "HEX": return 16;
            case "BIN": return 2;
            case "OCT": return 8;
            default: return 10;
        }
    }

    private JPanel createBasePanel(String baseName, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(5, 0));
        panel.setBackground(Color.WHITE);

        JButton button = new JButton(baseName);
        button.setFont(new Font("Monospaced", Font.BOLD, 12));
        button.setBackground(Color.LIGHT_GRAY);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.addActionListener(e -> changeBase(baseName));

        field.setFont(new Font("Monospaced", Font.PLAIN, 12));
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
        field.setEditable(false);
        field.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        panel.add(button, BorderLayout.WEST);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(Color.WHITE);

        displayField = new JTextField();
        displayField.setFont(new Font("Monospaced", Font.BOLD, 32));
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setEditable(false);
        displayField.setBackground(Color.WHITE);
        displayField.setForeground(Color.BLACK);
        displayField.setCaretColor(Color.BLACK);
        displayField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JPanel basesPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        basesPanel.setBackground(Color.WHITE);
        basesPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK),
                "Системы счисления",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Monospaced", Font.BOLD, 12),
                Color.BLACK
        ));

        decField = new JTextField("0");
        hexField = new JTextField("0");
        binField = new JTextField("0");
        octField = new JTextField("0");

        basesPanel.add(createBasePanel("DEC", decField));
        basesPanel.add(createBasePanel("HEX", hexField));
        basesPanel.add(createBasePanel("BIN", binField));
        basesPanel.add(createBasePanel("OCT", octField));

        buttonsPanel = new JPanel(new GridBagLayout());
        buttonsPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.insets = new Insets(3, 3, 3, 3);

        String[][] buttons = {
                {"A", "<<", ">>", "Clear", "<-"},
                {"B", "(", ")", "%", "/"},
                {"C", "7", "8", "9", "*"},
                {"D", "4", "5", "6", "-"},
                {"E", "1", "2", "3", "+"},
                {"F", "+/-", "0", ".", "="}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String text = buttons[row][col];
                JButton button = createButton(text);
                gbc.gridx = col;
                gbc.gridy = row;
                buttonsPanel.add(button, gbc);
            }
        }

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(displayField, BorderLayout.CENTER);
        topPanel.add(basesPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(buttonsPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Monospaced", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        if (text.equals("=")) {
            button.setBackground(Color.BLACK);
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Monospaced", Font.BOLD, 18));
        } else if (text.equals("Clear") || text.equals("<-")) {
            button.setBackground(Color.LIGHT_GRAY);
            button.setForeground(Color.BLACK);
            button.setFont(new Font("Monospaced", Font.BOLD, 14));
        } else if (text.matches("[A-F]")) {
            button.setFont(new Font("Monospaced", Font.BOLD, 14));
        }

        if (text.matches("[A-F]") && !currentBase.equals("HEX")) {
            button.setEnabled(false);
            button.setBackground(Color.LIGHT_GRAY);
            button.setForeground(Color.GRAY);
        }

        button.addActionListener(new ButtonClickListener());
        return button;
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            try {
                switch (command) {
                    case "Clear":
                        clearAll();
                        break;
                    case "<-":
                        backspace();
                        break;
                    case "=":
                        calculate();
                        break;
                    case "+/-":
                        toggleSign();
                        break;
                    case "<<":
                        performBitOperation(Operation.SHIFT_LEFT);
                        break;
                    case ">>":
                        performBitOperation(Operation.SHIFT_RIGHT);
                        break;
                    case "A": case "B": case "C": case "D": case "E": case "F":
                        if (currentBase.equals("HEX")) {
                            appendDigit(command);
                        }
                        break;
                    case "(": case ")":
                        appendSymbol(command);
                        break;
                    default:
                        if (isValidDigit(command)) {
                            appendDigit(command);
                        } else if (isOperator(command)) {
                            // ===== Пункт 6: Используем Enum для операций =====
                            Operation op = Operation.fromSymbol(command);
                            if (op != Operation.NONE) {
                                appendOperator(op);
                            }
                        }
                        break;
                }
                updateBasesFields();
            } catch (Exception ex) {
                displayField.setText("Ошибка");
            }
        }
    }

    private boolean isValidDigit(String digit) {
        int radix = getRadix();
        try {
            Integer.parseInt(digit, radix);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(String text) {
        return text.matches("[+\\-*/%]");
    }

    private void appendDigit(String digit) {
        if (isNewInput) {
            currentInput.setLength(0);
            isNewInput = false;
        }
        currentInput.append(digit);
        displayField.setText(currentInput.toString());
    }

    private void appendSymbol(String symbol) {
        currentInput.append(symbol);
        displayField.setText(currentInput.toString());
        isNewInput = false;
    }

    // ===== Пункт 6: Используем Enum вместо String =====
    private void appendOperator(Operation operator) {
        if (currentInput.length() > 0) {
            try {
                BigInteger value = parseCurrentValue();
                if (lastOperation != Operation.NONE) {
                    calculate();
                }
                currentValue = value;
                lastOperation = operator;
                currentInput.setLength(0);
                isNewInput = true;
            } catch (Exception e) {
                displayField.setText("Ошибка");
            }
        }
    }

    // ===== Пункт 6: Упрощенный calculate через Enum =====
    private void calculate() {
        if (currentInput.length() > 0 && lastOperation != Operation.NONE) {
            try {
                BigInteger secondOperand = parseCurrentValue();
                BigInteger result = BigInteger.ZERO;

                switch (lastOperation) {
                    case ADD:
                        result = calculator.add(currentValue, secondOperand);
                        break;
                    case SUBTRACT:
                        result = calculator.subtract(currentValue, secondOperand);
                        break;
                    case MULTIPLY:
                        result = calculator.multiply(currentValue, secondOperand);
                        break;
                    case DIVIDE:
                        result = calculator.divide(currentValue, secondOperand);
                        break;
                    case MODULUS:
                        result = calculator.mod(currentValue, secondOperand);
                        break;
                    default:
                        break;
                }

                displayValue(result);
                currentValue = result;
                currentInput.setLength(0);
                isNewInput = true;
                lastOperation = Operation.NONE;
            } catch (Exception e) {
                displayField.setText("Ошибка");
            }
        }
    }

    // ===== Пункт 6: Метод для битовых операций с использованием Enum =====
    private void performBitOperation(Operation operation) {
        try {
            BigInteger value = parseCurrentValue();
            BigInteger result = BigInteger.ZERO;

            switch (operation) {
                case SHIFT_LEFT:
                    result = calculator.shiftLeft(value, 1);
                    break;
                case SHIFT_RIGHT:
                    result = calculator.shiftRight(value, 1);
                    break;
                default:
                    return;
            }

            displayValue(result);
            currentValue = result;
            currentInput.setLength(0);
            isNewInput = true;
        } catch (Exception e) {
            displayField.setText("Ошибка");
        }
    }

    private void toggleSign() {
        if (currentInput.length() > 0) {
            try {
                BigInteger value = parseCurrentValue();
                value = value.negate();
                displayValue(value);
                currentInput.setLength(0);
                currentInput.append(formatValue(value));
                isNewInput = false;
            } catch (Exception e) {
                displayField.setText("Ошибка");
            }
        }
    }

    private void changeBase(String newBase) {
        try {
            if (currentInput.length() > 0) {
                currentValue = parseCurrentValue();
            }
            currentBase = newBase;
            displayValue(currentValue);
            refreshButtonsState();
        } catch (Exception e) {
            displayField.setText("Ошибка");
        }
    }

    private void refreshButtonsState() {
        Component[] components = buttonsPanel.getComponents();
        for (Component comp : components) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                String text = button.getText();
                if (text.matches("[A-F]")) {
                    button.setEnabled(currentBase.equals("HEX"));
                    if (currentBase.equals("HEX")) {
                        button.setBackground(Color.WHITE);
                        button.setForeground(Color.BLACK);
                    } else {
                        button.setBackground(Color.LIGHT_GRAY);
                        button.setForeground(Color.GRAY);
                    }
                }
            }
        }
    }

    private BigInteger parseCurrentValue() throws Exception {
        if (currentInput.length() == 0) {
            return currentValue;
        }

        String input = currentInput.toString().toUpperCase();
        try {
            int radix = getRadix();
            return new BigInteger(input, radix);
        } catch (NumberFormatException e) {
            throw new Exception("Неверное число для системы " + currentBase);
        }
    }

    private void displayValue(BigInteger value) {
        String displayStr = formatValue(value);
        displayField.setText(displayStr);
        currentInput.setLength(0);
        currentInput.append(displayStr);
    }

    private String formatValue(BigInteger value) {
        if (value.equals(BigInteger.ZERO)) {
            return "0";
        }
        int radix = getRadix();
        String result = value.toString(radix);
        return currentBase.equals("HEX") ? result.toUpperCase() : result;
    }

    private void updateBasesFields() {
        try {
            BigInteger value = parseCurrentValue();
            decField.setText(value.toString(10));
            hexField.setText(value.toString(16).toUpperCase());
            binField.setText(value.toString(2));
            octField.setText(value.toString(8));
        } catch (Exception e) {
            decField.setText("Ошибка");
            hexField.setText("Ошибка");
            binField.setText("Ошибка");
            octField.setText("Ошибка");
        }
    }

    private void clearAll() {
        currentInput.setLength(0);
        currentValue = BigInteger.ZERO;
        lastOperation = Operation.NONE;
        isNewInput = true;
        displayField.setText("0");
        updateBasesFields();
    }

    private void backspace() {
        if (currentInput.length() > 0) {
            currentInput.deleteCharAt(currentInput.length() - 1);
            if (currentInput.length() == 0) {
                displayField.setText("0");
                isNewInput = true;
            } else {
                displayField.setText(currentInput.toString());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalcInterface().setVisible(true);
        });
    }
}