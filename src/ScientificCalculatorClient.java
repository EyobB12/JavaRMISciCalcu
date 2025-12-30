import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.rmi.Naming;

public class ScientificCalculatorClient extends JFrame implements ActionListener {

    private JTextField display;
    private ScientificCalculator remoteCalc;
    private double firstValue = 0;
    private String operation = "";
    private boolean startNewNumber = true;


    private final Color BG_COLOR = new Color(28, 28, 28);
    private final Color DISPLAY_BG = new Color(40, 40, 40);
    private final Color NUM_BTN = new Color(60, 60, 60);
    private final Color OP_BTN = new Color(255, 152, 0);
    private final Color SCI_BTN = new Color(0, 150, 136);
    private final Color CLEAR_BTN = new Color(211, 47, 47);

    public ScientificCalculatorClient() {
        setTitle("Scientific Calculator Pro");
        setSize(400, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_COLOR);
        setLayout(new BorderLayout(15, 15));


        display = new JTextField("0");
        display.setFont(new Font("Monospaced", Font.BOLD, 42));
        display.setBackground(DISPLAY_BG);
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBorder(new EmptyBorder(25, 15, 25, 15));
        add(display, BorderLayout.NORTH);


        JPanel panel = new JPanel(new GridLayout(6, 4, 10, 10));
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(0, 15, 15, 15));

        String[] keys = {
                "sin", "cos", "tan", "log",
                "sqrt", "pow", "C", "Exit",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String k : keys) {
            JButton btn = createStyledButton(k);
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        connectServer();
        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setForeground(Color.WHITE);


        if (text.matches("[0-9.]")) btn.setBackground(NUM_BTN);
        else if (text.matches("[+\\-*/=]")) btn.setBackground(OP_BTN);
        else if (text.equals("C") || text.equals("Exit")) btn.setBackground(CLEAR_BTN);
        else btn.setBackground(SCI_BTN);


        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(btn.getBackground().brighter()); }
            public void mouseExited(MouseEvent e) { btn.setBackground(btn.getBackground().darker()); }
        });

        return btn;
    }

    private void connectServer() {
        try {
            remoteCalc = (ScientificCalculator) Naming.lookup("rmi://localhost/SCIENTIFIC_CALC");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Server not found. Please run the Server class first.");
        }
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        try {
            if (cmd.matches("[0-9.]")) {
                if (startNewNumber) { display.setText(cmd); startNewNumber = false; }
                else { display.setText(display.getText() + cmd); }
            } else if (cmd.matches("[+\\-*/]")) {
                firstValue = Double.parseDouble(display.getText());
                operation = cmd;
                startNewNumber = true;
            } else if (cmd.equals("=")) {
                double secondValue = Double.parseDouble(display.getText());
                double result = switch (operation) {
                    case "+" -> remoteCalc.add(firstValue, secondValue);
                    case "-" -> remoteCalc.subtract(firstValue, secondValue);
                    case "*" -> remoteCalc.multiply(firstValue, secondValue);
                    case "/" -> remoteCalc.divide(firstValue, secondValue);
                    case "pow" -> remoteCalc.power(firstValue, secondValue);
                    default -> secondValue;
                };
                display.setText(String.valueOf(result));
                startNewNumber = true;
            } else if (cmd.equals("C")) {
                display.setText("0");
                startNewNumber = true;
            } else if (cmd.equals("Exit")) {
                System.exit(0);
            } else {
                // Handle Scientific Unary Operations
                double val = Double.parseDouble(display.getText());
                double res = switch (cmd) {
                    case "sin" -> remoteCalc.sin(val);
                    case "cos" -> remoteCalc.cos(val);
                    case "tan" -> remoteCalc.tan(val);
                    case "log" -> remoteCalc.log(val);
                    case "sqrt" -> remoteCalc.squareRoot(val);
                    case "pow" -> {
                        firstValue = val;
                        operation = "pow";
                        yield 0.0;
                    }
                    default -> 0;
                };
                if (!cmd.equals("pow")) {
                    display.setText(String.valueOf(res));
                    startNewNumber = true;
                } else {
                    display.setText("");
                    startNewNumber = false;
                }
            }
        } catch (Exception ex) {
            display.setText("Error");
            startNewNumber = true;
        }
    }

    public static void main(String[] args) {
        new ScientificCalculatorClient();
    }
}