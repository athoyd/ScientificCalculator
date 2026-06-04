import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorGUI {
    private JFrame frame;
    private JPanel mainPanel;
    private JComboBox<String> menuDropdown;
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenu historyMenu;
    private JTextField textField;
    private DefaultListModel<String> history; // For managing history


    private StringBuilder expression = new StringBuilder(); // To build the user-entered expression
    private final CalculationHistory calculationHistory = new CalculationHistory(); // Manage calculation history

    public CalculatorGUI() {
        history = new DefaultListModel<>(); // Initialize history
        initializeGUI();
    }

    private void initializeGUI() {
        frame = new JFrame("Scientific Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(new BorderLayout());

        menuBar = new JMenuBar();
        fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        historyMenu = new JMenu("Calculation History");
        historyMenu.setVisible(false); // Initially hidden
        JMenuItem viewHistoryItem = new JMenuItem("View History");
        viewHistoryItem.addActionListener(e -> showCalculationHistory());
        historyMenu.add(viewHistoryItem);
        menuBar.add(historyMenu);

        frame.setJMenuBar(menuBar);

        JPanel menuPanel = new JPanel(new FlowLayout());
        JLabel menuLabel = new JLabel("Choose Operation: ");
        menuDropdown = new JComboBox<>(new String[]{
                "Perform Basic Calculations",
                "Perform Advanced Calculations",
                "Permutation and Combination",
                "Number Conversions",
                "Vector Functions"
        });
        menuDropdown.addActionListener(new DropdownListener());
        menuPanel.add(menuLabel);
        menuPanel.add(menuDropdown);
        frame.add(menuPanel, BorderLayout.NORTH);

        textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 16));
        textField.setEditable(false);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(textField, BorderLayout.CENTER);

        mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        frame.add(mainPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void loadBasicCalculations() {
        updateHistoryMenu();
        mainPanel.removeAll();

        String[] basicButtons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "X", "=", "+"
        };
        for (String label : basicButtons) {
            JButton button = createButton(label);
            mainPanel.add(button);
        }

        mainPanel.setLayout(new GridLayout(0, 4, 5, 5));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void loadAdvancedCalculations() {
        updateHistoryMenu();
        mainPanel.removeAll();

         String[] advancedButtons = {
            "sin", "cos", "tan", "log",
            "arcsin", "arccos", "arctan", "√",
            "^", "π", "(", ")",
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "X", "=", "+","."
        };
            for (String label : advancedButtons) {
            JButton button = createButton(label);
            mainPanel.add(button);
        }

        mainPanel.setLayout(new GridLayout(0, 4, 5, 5));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void loadPermutationCombination() {
        updateHistoryMenu();
        mainPanel.removeAll();

        String[] pcButtons = {
            "P", "C", "=",
            "X", "0", "1",
            "2", "3", "4",
            "5", "6", "7",
            "8", "9"
        };
            for (String label : pcButtons) {
            JButton button = createButton(label);
            mainPanel.add(button);
        }

        mainPanel.setLayout(new GridLayout(0, 4, 5, 5));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void loadNumberConversions() {
        updateHistoryMenu();
        mainPanel.removeAll();

        String[] conversionButtons = {
                "Binary to Decimal", "Binary to Hexadecimal",
                "Decimal to Binary", "Decimal to Hexadecimal",
                "A", "B", "C", "D",
                "E", "F", "7", "8",
                "9", "4", "5", "6",
                "1", "2", "3", "0", "X", "="
        };
        for (String label : conversionButtons) {
            JButton button = createButton(label);
            mainPanel.add(button);
        }

        mainPanel.setLayout(new GridLayout(0, 2, 10, 10));
        mainPanel.revalidate();
        mainPanel.repaint();
    }


        private void loadVectorFunctions() {
        updateHistoryMenu();
        mainPanel.removeAll();
    
        String[] vectorButtons = {
            "Vector Addition", "Vector Subtraction",
            "Magnitude", "X", "=", ","
        };
    
        String[] numberButtons = {
            "7", "8", "9",
            "4", "5", "6",
            "1", "2", "3",
            "0"
        };
    
        // Add remaining vector operation buttons
        for (String label : vectorButtons) {
            JButton button = createButton(label);
            mainPanel.add(button);
        }
    
        // Add numeric buttons
        for (String label : numberButtons) {
            JButton button = createButton(label);
            mainPanel.add(button);
        }
    
        mainPanel.setLayout(new GridLayout(0, 3, 5, 5));
        mainPanel.revalidate();
        mainPanel.repaint();
    }



    private JButton createButton(String label) {
        JButton button = new JButton(label);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.addActionListener(new ButtonClickListener(label));
        return button;
    }

    private void updateHistoryMenu() {
        if (!historyMenu.isVisible()) {
            historyMenu.setVisible(true);
        }
    }

    private void showCalculationHistory() {
        StringBuilder history = new StringBuilder("Calculation History:\n");
        for (String entry : calculationHistory.getHistory()) {
            history.append(entry).append("\n");
        }
        JOptionPane.showMessageDialog(frame, history.toString());
    }

    private void calculateResult() {
    try {
        // Get input from the text field
        String expressionStr = textField.getText();

        // Evaluate the expression
        String result = MathOperations.evaluateExpression(expressionStr);

        // Add the input and result to history
        history.addElement(expressionStr + " = " + result);

        // Display the result in the text field
        textField.setText(result);
    } catch (Exception ex) {
        // Display error messages
        textField.setText("Error: " + ex.getMessage());
    }
}



    
    private class DropdownListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedOption = (String) menuDropdown.getSelectedItem();
            switch (selectedOption) {
                case "Perform Basic Calculations":
                    loadBasicCalculations();
                    break;
                case "Perform Advanced Calculations":
                    loadAdvancedCalculations();
                    break;
                case "Permutation and Combination":
                    loadPermutationCombination();
                    break;
                case "Number Conversions":
                    loadNumberConversions();
                    break;
                case "Vector Functions":
                    loadVectorFunctions();
                    break;
            }
        }
    }
    

    private class ButtonClickListener implements ActionListener {
    private final String label;

    public ButtonClickListener(String label) {
        this.label = label;
    }

    @Override
public void actionPerformed(ActionEvent e) {
    if (label.equals("=")) {
        try {
            // Get the expression from the text field
            String inputExpression = textField.getText();
            System.out.println("Input Expression: " + inputExpression);

            // Evaluate the expression using MathOperations
            String result = MathOperations.evaluateExpression(inputExpression);
            System.out.println("Evaluated Result: " + result);

            // Display the result in the text field
            textField.setText(result);

            // Add the input and result to history
            calculationHistory.addEntry(inputExpression, result);

        } catch (NumberFormatException ex) {
            textField.setText("Error: Invalid Number");
            System.err.println("Invalid Number Error: " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            textField.setText("Error: " + ex.getMessage());
            System.err.println("Argument Error: " + ex.getMessage());
        } catch (Exception ex) {
            textField.setText("Error: Unsupported Operation");
            System.err.println("General Error: " + ex.getMessage());
        }
        // Clear the expression after evaluation
        expression.setLength(0);
    } else if (label.equals("X")) {
        // Clear the expression and the text field
        expression.setLength(0);
        textField.setText("");
    } else {
        // Append the button label to the expression
        expression.append(label);
        textField.setText(expression.toString());
    }
}

}

    

    public static void launchGUI() {
        SwingUtilities.invokeLater(CalculatorGUI::new);
    }
}