
import javax.swing.*;
import java.awt.*;

public class PinkCalculator {

    static JLabel expression;
    static JTextField display;

    static double firstNumber = 0;
    static String operator = "";
    static boolean newNumber = true;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Pink Aesthetic Calculator");
        frame.setSize(380, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBackground(new Color(255, 225, 235));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("♡ Pink Calculator ♡", SwingConstants.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 25));
        heading.setForeground(new Color(190, 70, 120));

        expression = new JLabel(" ", SwingConstants.RIGHT);
        expression.setFont(new Font("SansSerif", Font.PLAIN, 16));
        expression.setForeground(new Color(180, 100, 130));

        display = new JTextField("0");
        display.setFont(new Font("SansSerif", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(255, 250, 252));
        display.setForeground(new Color(130, 50, 90));
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel displayPanel = new JPanel(new BorderLayout(5, 8));
        displayPanel.setBackground(new Color(255, 225, 235));
        displayPanel.add(expression, BorderLayout.NORTH);
        displayPanel.add(display, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout(10, 15));
        topPanel.setBackground(new Color(255, 225, 235));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(displayPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(255, 225, 235));

        String[] buttons = {
            "C", "⌫", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "00", "0", ".", "="
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("SansSerif", Font.BOLD, 22));
            button.setFocusPainted(false);

            if ("÷×-+=".contains(text) || text.equals("%")) {
                button.setBackground(new Color(235, 140, 175));
                button.setForeground(Color.WHITE);
            } else if (text.equals("C") || text.equals("⌫")) {
                button.setBackground(new Color(250, 185, 205));
                button.setForeground(new Color(140, 50, 90));
            } else {
                button.setBackground(new Color(255, 245, 248));
                button.setForeground(new Color(150, 65, 100));
            }

            button.setBorder(BorderFactory.createLineBorder(
                new Color(245, 190, 210), 1
            ));

            button.addActionListener(e -> calculate(text));
            buttonPanel.add(button);
        }

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    static void calculate(String value) {

        if (value.matches("[0-9]+") || value.equals(".")) {

            if (newNumber) {
                display.setText(value.equals(".") ? "0." : value);
                newNumber = false;
            } else {
                if (value.equals(".") && display.getText().contains(".")) {
                    return;
                }
                display.setText(display.getText() + value);
            }

            if (!operator.isEmpty()) {
                expression.setText(format(firstNumber) + " " + operator + " " + display.getText());
            } else {
                expression.setText(display.getText());
            }

        } else if (value.equals("C")) {

            display.setText("0");
            expression.setText(" ");
            firstNumber = 0;
            operator = "";
            newNumber = true;

        } else if (value.equals("⌫")) {

            String current = display.getText();

            if (current.length() > 1) {
                display.setText(current.substring(0, current.length() - 1));
            } else {
                display.setText("0");
                newNumber = true;
            }

            if (!operator.isEmpty()) {
                expression.setText(format(firstNumber) + " " + operator + " " + display.getText());
            } else {
                expression.setText(display.getText());
            }

        } else if (value.equals("%")) {

            double number = Double.parseDouble(display.getText());
            display.setText(format(number / 100));
            expression.setText(display.getText());
            newNumber = true;

        } else if (value.equals("=")) {

            if (!operator.isEmpty() && !newNumber) {

                double secondNumber = Double.parseDouble(display.getText());
                double result = 0;

                String oldExpression = format(firstNumber) + " " + operator + " " + format(secondNumber);

                switch (operator) {
                    case "+":
                        result = firstNumber + secondNumber;
                        break;
                    case "-":
                        result = firstNumber - secondNumber;
                        break;
                    case "×":
                        result = firstNumber * secondNumber;
                        break;
                    case "÷":
                        if (secondNumber == 0) {
                            expression.setText(oldExpression);
                            display.setText("Cannot divide by zero");
                            operator = "";
                            newNumber = true;
                            return;
                        }
                        result = firstNumber / secondNumber;
                        break;
                }

                expression.setText(oldExpression + " =");
                display.setText(format(result));
                operator = "";
                newNumber = true;
            }

        } else {

            if (!operator.isEmpty() || newNumber) {
                return;
            }

            firstNumber = Double.parseDouble(display.getText());
            operator = value;
            expression.setText(format(firstNumber) + " " + operator);
            newNumber = true;
        }
    }

    static String format(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        }
        return String.valueOf(number);
    }
}
