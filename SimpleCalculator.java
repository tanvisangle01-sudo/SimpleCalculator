
import javax.swing.*;
import java.awt.*;

public class SimpleCalculator extends JFrame {

    private JTextField display;
    private JLabel expression;

    private double firstNumber, secondNumber, result;
    private String operator = "";
    private boolean newNumber = true;

    private final Color BACKGROUND = new Color(24, 27, 43);
    private final Color NUMBER_COLOR = new Color(45, 50, 72);
    private final Color OPERATOR_COLOR = new Color(100, 90, 220);
    private final Color ACTION_COLOR = new Color(220, 90, 110);
    private final Color EQUAL_COLOR = new Color(35, 175, 145);

    public SimpleCalculator() {

        setTitle("Simple Calculator");
        setSize(370, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(12, 12));

        JLabel heading = new JLabel("SIMPLE CALCULATOR");
        heading.setFont(new Font("Arial", Font.BOLD, 19));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(JLabel.CENTER);

        expression = new JLabel(" ");
        expression.setFont(new Font("Arial", Font.PLAIN, 17));
        expression.setForeground(Color.LIGHT_GRAY);
        expression.setHorizontalAlignment(JLabel.RIGHT);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 34));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setForeground(Color.WHITE);
        display.setBackground(new Color(35, 39, 59));
        display.setBorder(BorderFactory.createEmptyBorder(15, 12, 15, 12));

        JPanel displayPanel = new JPanel(new BorderLayout(8, 8));
        displayPanel.setBackground(BACKGROUND);
        displayPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        displayPanel.add(heading, BorderLayout.NORTH);
        displayPanel.add(expression, BorderLayout.CENTER);
        displayPanel.add(display, BorderLayout.SOUTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 10, 10));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(5, 15, 18, 15));

        String[] buttons = {
            "C", "DEL", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "−",
            "1", "2", "3", "+",
            "0", ".", "=", " "
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 21));
            button.setFocusPainted(false);
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));

            if (text.equals(" ")) {
                button.setVisible(false);
            } else {

                if (text.equals("C") || text.equals("DEL")) {
                    button.setBackground(ACTION_COLOR);
                }
                else if (text.equals("=")) {
                    button.setBackground(EQUAL_COLOR);
                }
                else if (text.equals("+") || text.equals("−")
                        || text.equals("×") || text.equals("÷")
                        || text.equals("%")) {
                    button.setBackground(OPERATOR_COLOR);
                }
                else {
                    button.setBackground(NUMBER_COLOR);
                }

                button.addActionListener(e -> handleInput(text));
            }

            panel.add(button);
        }

        add(displayPanel, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
    }

    private void handleInput(String value) {

        if (value.matches("[0-9]")) {

            if (newNumber || display.getText().equals("0")) {
                display.setText(value);
            } else {
                display.setText(display.getText() + value);
            }

            newNumber = false;

            if (!operator.isEmpty()) {
                expression.setText(
                    formatResult(firstNumber) + " "
                    + getSymbol(operator) + " " + display.getText()
                );
            }
        }

        else if (value.equals(".")) {

            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }

            if (!operator.isEmpty()) {
                expression.setText(
                    formatResult(firstNumber) + " "
                    + getSymbol(operator) + " " + display.getText()
                );
            }
        }

        else if (value.equals("C")) {

            display.setText("0");
            expression.setText(" ");
            firstNumber = 0;
            secondNumber = 0;
            operator = "";
            newNumber = true;
        }

        else if (value.equals("DEL")) {

            String current = display.getText();

            if (current.equals("Cannot divide by zero")) {
                display.setText("0");
                expression.setText(" ");
                newNumber = true;
            }
            else if (!newNumber) {

                if (current.length() > 1) {
                    display.setText(
                        current.substring(0, current.length() - 1)
                    );
                } else {
                    display.setText("0");
                    newNumber = true;
                }

                if (!operator.isEmpty()) {
                    expression.setText(
                        formatResult(firstNumber) + " "
                        + getSymbol(operator) + " " + display.getText()
                    );
                }
            }
        }

        else if (value.equals("%")) {

            double number = Double.parseDouble(display.getText());
            display.setText(formatResult(number / 100));
            newNumber = true;

            if (!operator.isEmpty()) {
                expression.setText(
                    formatResult(firstNumber) + " "
                    + getSymbol(operator) + " " + display.getText()
                );
            } else {
                expression.setText(display.getText() + " %");
            }
        }

        else if (value.equals("=")) {

            if (!operator.isEmpty() && !newNumber) {
                calculate();
                operator = "";
            }
        }

        else {

            if (!display.getText().equals("Cannot divide by zero")) {

                if (!operator.isEmpty() && !newNumber) {
                    calculate();
                }

                if (!display.getText().equals("Cannot divide by zero")) {

                    firstNumber = Double.parseDouble(display.getText());

                    switch (value) {
                        case "+":
                            operator = "+";
                            break;
                        case "−":
                            operator = "-";
                            break;
                        case "×":
                            operator = "*";
                            break;
                        case "÷":
                            operator = "/";
                            break;
                    }

                    expression.setText(
                        formatResult(firstNumber) + " "
                        + getSymbol(operator)
                    );

                    newNumber = true;
                }
            }
        }
    }

    private void calculate() {

        secondNumber = Double.parseDouble(display.getText());

        String calculation = formatResult(firstNumber) + " "
                + getSymbol(operator) + " "
                + formatResult(secondNumber) + " =";

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":

                if (secondNumber == 0) {
                    display.setText("Cannot divide by zero");
                    expression.setText(calculation);
                    operator = "";
                    newNumber = true;
                    return;
                }

                result = firstNumber / secondNumber;
                break;
        }

        expression.setText(calculation);
        display.setText(formatResult(result));

        firstNumber = result;
        newNumber = true;
    }

    private String getSymbol(String op) {

        switch (op) {
            case "+":
                return "+";
            case "-":
                return "−";
            case "*":
                return "×";
            case "/":
                return "÷";
            default:
                return op;
        }
    }

    private String formatResult(double number) {

        if (number == (long) number) {
            return String.valueOf((long) number);
        }

        return String.valueOf(number);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            SimpleCalculator calculator = new SimpleCalculator();
            calculator.setVisible(true);
        });
    }
}
