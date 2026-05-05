import java.util.Scanner;

public class Main {

    static double balance = 1500.0;
    static Scanner scanner = new Scanner(System.in);
    static String lastTransaction = "";

    public static void main(String[] args) {
        String welcomeMessage = greetings();

        boolean running = true;

        while (running) {
            clearScreen();
            System.out.println(welcomeMessage);
            displayMenu();

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    clearScreen();
                    showBalance();
                    break;
                case "2":
                    clearScreen();
                    depositMoney();
                    break;
                case "3":
                    clearScreen();
                    withdrawMoney();
                    break;
                case "4":
                    clearScreen();
                    showLastTransaction();
                    break;
                case "5":
                    System.out.println("Thank you for choosing us. Have a great day!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection! Press Enter to try again.");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;
            }
        }
        scanner.close();
    }

    public static String greetings() {
        System.out.println("Please enter your first and last name.");
        String fullName = scanner.nextLine();

        if (fullName.trim().isEmpty()) {
            fullName = "Valued Customer";
        }

        return "Welcome, " + fullName + " !";
    }

    public static void displayMenu() {
        System.out.println("\n********** MAIN MENU **********");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. View Last Transaction");
        System.out.println("5. Exit");
        System.out.print("Please choose an option: ");
    }

    public static void showBalance() {
        System.out.println("\n--------------------------------");
        System.out.printf("Current Account Balance: %.2f TL\n", balance);
        System.out.println("--------------------------------");
        System.out.println("\nPress Enter to return to menu...");
        scanner.nextLine();
        scanner.nextLine();
    }

    public static void showLastTransaction() {
        if(lastTransaction.isEmpty()){
            System.out.println("Your recent transactions are empty.");
        } else {
            System.out.println("--------------------------------");
            System.out.println("Last Transaction: " + lastTransaction);
            System.out.println("--------------------------------");
        }

        System.out.println("\nPress Enter to return to menu...");
        scanner.nextLine();
        scanner.nextLine();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void withdrawMoney() {
        boolean isDone = false;

        while (!isDone) {
            System.out.println("Please enter the amount of money you wish to withdraw. Press x to return to the main menu.");
            String input = scanner.next(); //We first receive the input as a string.

            // Case 1: Did user enter "x"?
            if (input.equalsIgnoreCase("x")) {
                System.out.println("Returning to main menu...");
                isDone = true;
            } else {
                //Case 2: Did user enter a double?
                try {
                    double amount = Double.parseDouble(input); //
                    if (amount > balance) {
                        System.out.println("Your balance is insufficient. Your balance: " + balance);
                    } else if (amount <= 0) {
                        System.out.println("You entered an invalid amount. Please try again.");
                    } else {
                        balance -= amount;
                        System.out.println("Your withdrawal request has been successfully completed.\n " +
                                "Your current balance: " + balance);
                        lastTransaction = "Withdrawal: " + amount;
                        System.out.println("\nPress Enter to return to menu...");
                        scanner.nextLine();
                        scanner.nextLine();
                        isDone = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number or 'x' to exit.");
                }
            }
        }
    }

    public static void depositMoney() {
        boolean isDone = false;

        while (!isDone) {
            System.out.println("Please enter the amount of money you wish to deposit. Press x to return to the main menu.");
            String input = scanner.next(); //We first receive the input as a string.

            // Case 1: Did user enter "x"?
            if (input.equalsIgnoreCase("x")) {
                System.out.println("Returning to main menu...");
                isDone = true;
            } else {
                //Case 2: Did user enter a double?
                try {
                    double amount = Double.parseDouble(input); //
                    if (amount <= 0) {
                        System.out.println("You entered an invalid amount. Please try again.");
                    } else {
                        balance += amount;
                        System.out.println("Your deposit request has been successfully completed.\n " +
                                "Your current balance: " + balance);
                        lastTransaction = "Deposit: " + amount;
                        System.out.println("\nPress Enter to return to menu...");
                        scanner.nextLine();
                        scanner.nextLine();
                        isDone = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number or 'x' to exit.");
                }
            }
        }
    }


}
