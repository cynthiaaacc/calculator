import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.FlowLayout;
import java.awt.Font;

public class CalculatorGUI {

    public CalculatorGUI() {

        JFrame window = new JFrame("Calculator");

        window.setSize(400, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);

        JPanel p = new JPanel();
        p.setLayout(new FlowLayout(FlowLayout.CENTER));
        window.add(p);

        JLabel label = new JLabel("Welcome to Calculator");
        label.setFont(new Font("Tahoma", Font.BOLD, 16));
        label.setHorizontalAlignment(JLabel.CENTER);
        p.add(label);
        
        JTextField textField = new JTextField(10);
        p.add(textField);
    
        

        window.setVisible(true);

    }
}
