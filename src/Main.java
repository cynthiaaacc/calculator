import java.util.Scanner;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new CalculatorGUI());

       
    }

    public static void menu() {
        System.out.println("===== CALCULATOR =====");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
    }

    public static int getUserChoice(Scanner sc){
        System.out.println("Select one option from the menu: ");
        int menuOption = sc.nextInt();
        return menuOption;
    }
}