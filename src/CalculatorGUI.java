import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.Timer;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

public class CalculatorGUI {

    public CalculatorGUI() {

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
        window.add(p, BorderLayout.NORTH);

        JPanel calculatorPanel = new JPanel();
        calculatorPanel.setLayout(new GridLayout(0, 4, 0, 0));

        calculatorPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
        calculatorPanel.setBackground(bgColor);
        window.add(calculatorPanel, BorderLayout.CENTER);

        calculatorPanel.add(createButton("<=", lightGrey, lightGreyHover));
        calculatorPanel.add(createButton("AC", lightGrey, lightGreyHover));
        calculatorPanel.add(createButton("%", lightGrey, lightGreyHover));
        calculatorPanel.add(createButton("/", orange, orangeHover));
        calculatorPanel.add(createButton("7", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("8", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("9", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("x", orange, orangeHover));
        calculatorPanel.add(createButton("4", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("5", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("6", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("-", orange, orangeHover));
        calculatorPanel.add(createButton("1", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("2", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("3", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("+", orange, orangeHover));
        calculatorPanel.add(createButton("+/-", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("0", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton(",", darkGrey, darkGreyHover));
        calculatorPanel.add(createButton("=", orange, orangeHover));

        window.setVisible(true);

    }

    public JButton createButton(String text, Color color, Color hoverColor){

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
