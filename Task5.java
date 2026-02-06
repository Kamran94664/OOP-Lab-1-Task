package Task;
import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

    String correctUsername = "admin";
        String correctPassword = "1234";

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (username.equals(correctUsername) && password.equals(correctPassword)) {

            System.out.println("\nLogin successful!");
            double balance = 1000.0;
            char choice;

            do {
                System.out.println("\n** Welcome to Bank of Pakistan **");
                System.out.println("1. Deposit Money");
                System.out.println("2. Withdraw Amount");
                System.out.println("3. Account Status");
                System.out.print("Select your choice: ");

                int option = sc.nextInt();

                switch (option) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();
                        balance += deposit;
                        System.out.println("Amount deposited successfully.");
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Please collect your cash.");
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;

                    case 3:
                        System.out.println("Account Holder: " + username);
                        System.out.println("Current Balance: $" + balance);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

                System.out.println("\nAccount Holder: " + username);
                System.out.println("Remaining Balance: $" + balance);

                System.out.print("\nDo you want to continue? (y/Y): ");
                choice = sc.next().charAt(0);

            } while (choice == 'y' || choice == 'Y');

        } else {
            System.out.println("\nInvalid username or password!");
        }

        sc.close();
    }
}