
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

public class CalculatorGUI {

    public CalculatorGUI() {

        // Colores
        Color lightGrey = new Color(175, 175, 175);
        Color lightGreyHover = new Color(205, 205, 205);
        Color darkGrey = new Color(107, 105, 105);
        Color darkGreyHover = new Color(183, 183, 183);
        Color orange = new Color(255, 146, 0);
        Color orangeHover = new Color(255, 196, 0);
        Color bgColor = new Color(28, 28, 28);

        JFrame window = new JFrame("Calculator");

        window.setSize(400, 600);
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        
        JPanel p = new JPanel();
        p.setLayout(new BorderLayout());
        p.setBackground(bgColor);
        window.add(p, BorderLayout.NORTH);

        JTextField textField = new JTextField("0");
        textField.setFont(new Font("Helvetica Neue", Font.PLAIN, 60));
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setForeground(Color.WHITE);
        textField.setBackground(bgColor);
        textField.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 20));
        textField.setFocusable(false);
        textField.setPreferredSize(new Dimension(380, 120));

        p.add(textField, BorderLayout.CENTER);

        JPanel calculatorPanel = new JPanel();
        calculatorPanel.setLayout(new GridLayout(0, 4, 0, 0));
        calculatorPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
        calculatorPanel.setBackground(bgColor);
        window.add(calculatorPanel, BorderLayout.CENTER);

        // HashMap para guardar los botones
        Map<String, JButton> buttons = new HashMap<>();
        InputMap inputMap = window.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);

        inputMap.put(KeyStroke.getKeyStroke("BACK_SPACE"), "<=");
        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "AC");
        inputMap.put(KeyStroke.getKeyStroke('º'), "+/-");
        inputMap.put(KeyStroke.getKeyStroke('%'), "%");
        inputMap.put(KeyStroke.getKeyStroke('/'), "/");
        inputMap.put(KeyStroke.getKeyStroke('-'), "-");
        inputMap.put(KeyStroke.getKeyStroke('+'), "+");
        inputMap.put(KeyStroke.getKeyStroke(','), ",");
        inputMap.put(KeyStroke.getKeyStroke('='), "=");
        inputMap.put(KeyStroke.getKeyStroke('*'), "x");

        // Crear botones
        addCalculatorButton(calculatorPanel, "<=", lightGrey, lightGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "AC", lightGrey, lightGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "%", lightGrey, lightGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "/", orange, orangeHover, buttons);

        addCalculatorButton(calculatorPanel, "7", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "8", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "9", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "x", orange, orangeHover, buttons);

        addCalculatorButton(calculatorPanel, "4", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "5", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "6", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "-", orange, orangeHover, buttons);

        addCalculatorButton(calculatorPanel, "1", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "2", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "3", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "+", orange, orangeHover, buttons);

        addCalculatorButton(calculatorPanel, "+/-", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "0", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, ",", darkGrey, darkGreyHover, buttons);
        addCalculatorButton(calculatorPanel, "=", orange, orangeHover, buttons);

        ActionMap actionMap = window.getRootPane().getActionMap();

        for (Map.Entry<String, JButton> entry : buttons.entrySet()) {
            String key = entry.getKey();

            //Action listener para numeros
            if (key.matches("[0-9]")) {
                entry.getValue().addActionListener(e -> {
                    String currentText = textField.getText();

                    if (currentText.equals("0")) {
                        textField.setText(key);
                    } else {
                        textField.setText(currentText + key);
                    }
                    
                });
            }

            //Action listener teclas especiales
            if (key.equals("<=")) {
                entry.getValue().addActionListener(e -> {
                    String currentText = textField.getText();

                    if (currentText.length() <= 1) {
                        textField.setText("0");
                    } else {
                        textField.setText(currentText.substring(0, currentText.length() - 1));
                    }
                });
            }

            if (key.equals("AC")) {
                entry.getValue().addActionListener(e -> {
                    textField.setText("0");
                });
            }

            if (key.equals("+/-")) {
                entry.getValue().addActionListener(e -> {
                    String currentText = textField.getText();

                    if (currentText.startsWith("-")) {
                        textField.setText(currentText.substring(1));
                    } else {
                        textField.setText("-" + currentText);
                    }
                });
            }



            if (key.length() == 1) {
                inputMap.put(KeyStroke.getKeyStroke(key), key);
            }

            actionMap.put(key, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    entry.getValue().doClick();
                }
            });
        }

        window.setVisible(true);
    }

    private void addCalculatorButton(
        JPanel panel,
        String text,
        Color color,
        Color hoverColor,
        Map<String, JButton> buttons
    ) {
        JButton button = createButton(text, color, hoverColor);

        buttons.put(text, button);
        panel.add(button);
    }

    public JButton createButton(String text, Color color, Color hoverColor) {

        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {

                int diameter = Math.min(getWidth(), getHeight()) - 8;

                int x = (getWidth() - diameter) / 2;
                int y = (getHeight() - diameter) / 2;

                g.setColor(getBackground());
                g.fillOval(x, y, diameter, diameter);

                super.paintComponent(g);
            }
        };

        button.getModel().addChangeListener(event -> {
            if (button.getModel().isPressed()) {
                button.setBackground(hoverColor);
            } else {
                button.setBackground(color);
            }
        });

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Helvetica Neue", Font.PLAIN, 24));
        button.setFocusable(true);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        return button;
    }

    
}
