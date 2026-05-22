import Bank.BankDetails;
import Bank.BankException;
import Bank.BankSystem;

import java.util.Scanner;

import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Welcome to the Bank System ===");

            System.out.print("Enter Account Id: ");
            int accId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Account Type (Savings/Current): ");
            String accType = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            BankDetails bd = new BankDetails();
            bd.setAccId(accId);
            bd.setName(name);
            bd.setAccType(accType);
            bd.setBalance(balance);

            BankSystem bs = new BankSystem(bd.getAccId(), bd.getName(), bd.getAccType(), bd.getBalance());

            int choice;
            do {
                System.out.println("\nChoose an option:");
                System.out.println("1. Deposit");
                System.out.println("2. Withdrawal");
                System.out.println("3. Check Balance");
                System.out.println("4. Balance Inquiry");
                System.out.println("5. Notification");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double depositAmt = sc.nextDouble();
                        bs.deposit(depositAmt);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmt = sc.nextDouble();
                        bs.withdrawal(withdrawAmt);
                        break;
                    case 3:
                        bs.checkBalance();
                        break;
                    case 4:
                        bs.balanceInquire();
                        break;
                    case 5:
                        bs.notification();
                        break;
                    case 6:
                        System.out.println("Thank you for using the Bank System. Goodbye!");
                        exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } while (true);

        } catch (BankException.NegativeAmt e) {
            System.out.println("Error: Amount cannot be negative.");
        } catch (BankException.InsufficientAmt e) {
            System.out.println("Error: Insufficient balance for withdrawal.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}