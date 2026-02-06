package Task;
import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do{
        float subtotal = 0;

            System.out.print("Enter number of items: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.println("Enter items (first item’s name and then price):");

            for (int i = 1; i <= n; i++) {
                System.out.print("Item name: ");
                String itemName = sc.nextLine();

                System.out.print("Price: ");
                float price = sc.nextFloat();
                sc.nextLine(); // consume newline

                subtotal += price;
            }
            float    discountPercent = 10;
            float discountAmount = subtotal * discountPercent / 100;
            float totalBeforeTax = subtotal - discountAmount;

            float salesTaxPercent = 5;
            float salesTax = totalBeforeTax * salesTaxPercent / 100;

            float invoiceTotal = totalBeforeTax + salesTax;
            System.out.print("\n------ INVOICE ------");
            System.out.printf("Subtotal:          $%.2f%n", subtotal);
            System.out.println("Discount percent:  " + (int) discountPercent);
            System.out.printf("Discount amount:   $%.2f%n", discountAmount);
            System.out.printf("Total before tax:  $%.2f%n", totalBeforeTax);
            System.out.println("Sales tax:         " + (int) salesTaxPercent);
            System.out.printf("Invoice total:     $%.2f%n", invoiceTotal);

            System.out.print("\nContinue (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
    }
}

