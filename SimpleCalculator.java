
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField display;
    JLabel expression;

    double firstNumber = 0;
    String operator = "";
    boolean newNumber = true;

    // Constructor
    SimpleCalculator() {

        setTitle("Simple Calculator");
        setSize(350, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top panel
        JPanel top = new JPanel(new BorderLayout());

        expression = new JLabel(" ");
        expression.setHorizontalAlignment(JLabel.RIGHT);
        expression.setForeground(Color.GRAY);
        expression.setFont(new Font("Arial", Font.PLAIN, 16));

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);

        top.add(expression, BorderLayout.NORTH);
        top.add(display, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);

        // Button panel
        JPanel panel = new JPanel(new GridLayout(0, 4, 8, 8));
        panel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        String buttons[] = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", ".", "+",
            "="
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 22));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Format result
    String format(double number) {

        return BigDecimal.valueOf(number)
                .stripTrailingZeros()
                .toPlainString();
    }

    // Button event handling
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        // Number buttons
        if (command.matches("[0-9]")) {

            if (newNumber || display.getText().equals("Error")) {

                display.setText(command);
                expression.setText(" ");
                newNumber = false;

            } else {

                display.setText(display.getText() + command);
            }

        }

        // Decimal button
        else if (command.equals(".")) {

            if (newNumber || display.getText().equals("Error")) {

                display.setText("0.");
                expression.setText(" ");
                newNumber = false;

            } else if (!display.getText().contains(".")) {

                display.setText(display.getText() + ".");
            }

        }

        // Clear button
        else if (command.equals("C")) {

            display.setText("0");
            expression.setText(" ");

            firstNumber = 0;
            operator = "";
            newNumber = true;

        }

        // Equal button
        else if (command.equals("=")) {

            if (!operator.isEmpty()) {

                double secondNumber =
                    Double.parseDouble(display.getText());

                String calculation =
                    format(firstNumber) + " "
                    + operator + " "
                    + format(secondNumber) + " =";

                double result = 0;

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

                            display.setText("Error");
                            expression.setText(calculation);

                            operator = "";
                            newNumber = true;
                            return;
                        }

                        result = firstNumber / secondNumber;
                        break;
                }

                if (Double.isFinite(result)) {

                    expression.setText(calculation);
                    display.setText(format(result));

                } else {

                    display.setText("Error");
                    expression.setText(calculation);
                }

                operator = "";
                newNumber = true;
            }

        }

        // Operator buttons
        else {

            if (!display.getText().equals("Error")) {

                firstNumber =
                    Double.parseDouble(display.getText());

                operator = command;

                expression.setText(
                    format(firstNumber) + " " + operator
                );

                newNumber = true;
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        new SimpleCalculator();
    }
}