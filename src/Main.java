import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int option = 0;

        while(option != 5){
            menu();
            option = getUserChoice(sc);

            switch (option) {
                case 1:
                    System.out.println("Addition selected");
                    break;

                case 2:
                    System.out.println("Subtraction selected");
                    break;

                case 3:
                    System.out.println("Multiplication selected");
                    break;

                case 4:
                    System.out.println("Division selected");
                    break;

                case 5:
                    System.out.println("See you soon!");
                    break;
                
                default:
                    System.out.println("Invalid option. Try again.");
            }

        }

        sc.close();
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