import java.util.Scanner;

public class ATMInterface {

    private static int pin = 1234;
    private static int attempts = 3;

    private static final String LINE =
            "================================================";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMService atm = new ATMService(5000);

        displayWelcome();

        if (!login(sc)) {
            System.out.println("\n" + LINE);
            System.out.println("          ACCOUNT ACCESS DENIED");
            System.out.println(LINE);
            sc.close();
            return;
        }

        int choice = 0;

        do {
            try {
                displayMenu();

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        atm.checkBalance();
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: Rs. ");
                        double deposit = Double.parseDouble(sc.nextLine());
                        atm.deposit(deposit);
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: Rs. ");
                        double withdraw = Double.parseDouble(sc.nextLine());
                        atm.withdraw(withdraw);
                        break;

                    case 4:
                        atm.showTransactionHistory();
                        break;

                    case 5:
                        atm.showMiniStatement();
                        break;

                    case 6:
                        changePin(sc);
                        break;

                    case 7:
                        displayExitMessage();
                        break;

                    default:
                        System.out.println("\n[ERROR] Invalid menu option.");
                        System.out.println("Please select an option from 1 to 7.");
                }

            } catch (NumberFormatException e) {
                System.out.println("\n[ERROR] Invalid input.");
                System.out.println("Please enter a valid numeric value.");
            }

        } while (choice != 7);

        sc.close();
    }

    private static void displayWelcome() {

        System.out.println("\n" + LINE);
        System.out.println("              WELCOME TO ATM");
        System.out.println("             BANKING SERVICES");
        System.out.println(LINE);
    }

    private static void displayMenu() {

        System.out.println("\n" + LINE);
        System.out.println("                  ATM MENU");
        System.out.println(LINE);
        System.out.println("  1.  Check Balance");
        System.out.println("  2.  Deposit Money");
        System.out.println("  3.  Withdraw Money");
        System.out.println("  4.  Transaction History");
        System.out.println("  5.  Mini Statement");
        System.out.println("  6.  Change PIN");
        System.out.println("  7.  Exit");
        System.out.println(LINE);
    }

    private static boolean login(Scanner sc) {

        while (attempts > 0) {

            try {
                System.out.print("\nEnter your PIN: ");
                int enteredPin = Integer.parseInt(sc.nextLine());

                if (enteredPin == pin) {
                    System.out.println("\n" + LINE);
                    System.out.println("              LOGIN SUCCESSFUL");
                    System.out.println("          Welcome to Banking Services");
                    System.out.println(LINE);
                    return true;
                }

                attempts--;

                System.out.println("\n[ERROR] Incorrect PIN.");

                if (attempts > 0) {
                    System.out.println("Remaining attempts: " + attempts);
                }

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please enter a valid numeric PIN.");
            }
        }

        return false;
    }

    private static void changePin(Scanner sc) {

        try {
            System.out.print("\nEnter current PIN: ");
            int oldPin = Integer.parseInt(sc.nextLine());

            if (oldPin != pin) {
                System.out.println("[ERROR] Incorrect current PIN.");
                return;
            }

            System.out.print("Enter new 4-digit PIN: ");
            int newPin = Integer.parseInt(sc.nextLine());

            if (newPin < 1000 || newPin > 9999) {
                System.out.println("[ERROR] PIN must contain exactly 4 digits.");
                return;
            }

            System.out.print("Confirm new PIN: ");
            int confirmPin = Integer.parseInt(sc.nextLine());

            if (newPin == confirmPin) {
                pin = newPin;
                System.out.println("\n[SUCCESS] PIN changed successfully!");
            } else {
                System.out.println("\n[ERROR] PIN confirmation does not match.");
            }

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid PIN. Enter numbers only.");
        }
    }

    private static void displayExitMessage() {

        System.out.println("\n" + LINE);
        System.out.println("       THANK YOU FOR BANKING WITH US!");
        System.out.println("              HAVE A NICE DAY!");
        System.out.println(LINE);
    }
}