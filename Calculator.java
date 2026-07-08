import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;
    private String currentInput = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean startNewInput = true;

    public Calculator() {
        setTitle("Digital Calculator");
        setSize(360, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 32));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setPreferredSize(new Dimension(360, 80));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
                "C", "⌫", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setFocusPainted(false);
            styleButton(btn, text);
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        setLayout(new BorderLayout(5, 5));
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private void styleButton(JButton btn, String text) {
        switch (text) {
            case "C":
            case "⌫":
                btn.setBackground(new Color(255, 87, 87));
                btn.setForeground(Color.WHITE);
                break;
            case "/":
            case "*":
            case "-":
            case "+":
            case "=":
                btn.setBackground(new Color(255, 159, 28));
                btn.setForeground(Color.WHITE);
                break;
            default:
                btn.setBackground(new Color(60, 60, 60));
                btn.setForeground(Color.WHITE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "C":
                currentInput = "";
                firstOperand = 0;
                operator = "";
                startNewInput = true;
                display.setText("0");
                break;

            case "⌫":
                if (!currentInput.isEmpty()) {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                    display.setText(currentInput.isEmpty() ? "0" : currentInput);
                }
                break;

            case "±":
                if (!currentInput.isEmpty() && !currentInput.equals("0")) {
                    if (currentInput.startsWith("-")) {
                        currentInput = currentInput.substring(1);
                    } else {
                        currentInput = "-" + currentInput;
                    }
                    display.setText(currentInput);
                }
                break;

            case "%":
                if (!currentInput.isEmpty()) {
                    double value = Double.parseDouble(currentInput) / 100;
                    currentInput = formatResult(value);
                    display.setText(currentInput);
                }
                break;

            case "+":
            case "-":
            case "*":
            case "/":
                if (!currentInput.isEmpty()) {
                    firstOperand = Double.parseDouble(currentInput);
                    operator = command;
                    startNewInput = true;
                    currentInput = "";
                }
                break;

            case "=":
                if (!operator.isEmpty() && !currentInput.isEmpty()) {
                    double secondOperand = Double.parseDouble(currentInput);
                    double result = calculate(firstOperand, secondOperand, operator);
                    currentInput = formatResult(result);
                    display.setText(currentInput);
                    operator = "";
                    startNewInput = true;
                }
                break;

            case ".":
                if (!currentInput.contains(".")) {
                    currentInput = currentInput.isEmpty() ? "0." : currentInput + ".";
                    display.setText(currentInput);
                }
                break;

            default: // digits 0-9
                if (startNewInput) {
                    currentInput = command.equals("0") ? "0" : command;
                    startNewInput = false;
                } else {
                    if (currentInput.equals("0")) {
                        currentInput = command;
                    } else {
                        currentInput += command;
                    }
                }
                display.setText(currentInput);
        }
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
                    return 0;
                }
                return a / b;
            default: return b;
        }
    }

    private String formatResult(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        } else {
            return String.valueOf(value);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator calculator = new Calculator();
            calculator.setVisible(true);
        });
    }
}
