import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    private final JTextField display = new JTextField("0");
    private double firstNum = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(320, 440);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        display.setFont(new Font("SansSerif", Font.BOLD, 30));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        String[] buttons = {
            "C", "⌫", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
            btn.setFocusPainted(false);
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if ("0123456789".contains(cmd)) {
            if (startNewNumber || display.getText().equals("0")) {
                display.setText(cmd);
                startNewNumber = false;
            } else {
                display.setText(display.getText() + cmd);
            }
        } else if (cmd.equals(".")) {
            if (startNewNumber) {
                display.setText("0.");
                startNewNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        } else if (cmd.equals("C")) {
            display.setText("0");
            firstNum = 0;
            operator = "";
            startNewNumber = true;
        } else if (cmd.equals("⌫")) {
            String t = display.getText();
            display.setText(t.length() > 1 ? t.substring(0, t.length() - 1) : "0");
        } else if (cmd.equals("±")) {
            double val = Double.parseDouble(display.getText());
            display.setText(format(-val));
        } else if (cmd.equals("%")) {
            double val = Double.parseDouble(display.getText());
            display.setText(format(val / 100.0));
        } else if ("+-*/".contains(cmd)) {
            firstNum = Double.parseDouble(display.getText());
            operator = cmd;
            startNewNumber = true;
        } else if (cmd.equals("=") && !operator.isEmpty()) {
            double secondNum = Double.parseDouble(display.getText());
            double result;
            switch (operator) {
                case "+": result = firstNum + secondNum; break;
                case "-": result = firstNum - secondNum; break;
                case "*": result = firstNum * secondNum; break;
                case "/":
                    if (secondNum == 0) {
                        display.setText("Error");
                        operator = "";
                        startNewNumber = true;
                        return;
                    }
                    result = firstNum / secondNum;
                    break;
                default: return;
            }
            display.setText(format(result));
            operator = "";
            startNewNumber = true;
        }
    }

    private String format(double val) {
        return (val == (long) val) ? String.valueOf((long) val) : String.valueOf(val);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}