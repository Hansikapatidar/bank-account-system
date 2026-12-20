import exception.BankException;
import model.Account;
import model.Transaction;
import service.BankService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/** Bank Account System - console menu. */
public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();
        Scanner sc = new Scanner(System.in);
        System.out.println("=== BANK ACCOUNT SYSTEM ===");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Create account   2. Deposit        3. Withdraw");
            System.out.println("4. Transfer         5. Check balance  6. Mini statement");
            System.out.println("7. Add interest     8. All accounts   9. Export statement");
            System.out.println("0. Exit");
            int choice = readInt(sc, "Choice: ");
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Account type (1 = Savings, 2 = Current): ");
                        String type = sc.nextLine().trim().equals("2") ? "CURRENT" : "SAVINGS";
                        System.out.print("Holder name: ");
                        String name = sc.nextLine();
                        double opening = readDouble(sc, "Opening balance: ");
                        System.out.println("Created: " + bank.createAccount(type, name, opening));
                        break;
                    case 2:
                        bank.deposit(readText(sc, "Account number: "), readDouble(sc, "Amount: "));
                        System.out.println("Deposit successful.");
                        break;
                    case 3:
                        bank.withdraw(readText(sc, "Account number: "), readDouble(sc, "Amount: "));
                        System.out.println("Withdrawal successful.");
                        break;
                    case 4:
                        String from = readText(sc, "From account: ");
                        String to = readText(sc, "To account: ");
                        bank.transfer(from, to, readDouble(sc, "Amount: "));
                        System.out.println("Transfer successful.");
                        break;
                    case 5:
                        System.out.println(bank.getAccount(readText(sc, "Account number: ")));
                        break;
                    case 6:
                        List<Transaction> list = bank.getAccount(readText(sc, "Account number: ")).getTransactions();
                        int start = Math.max(0, list.size() - 5);
                        list.subList(start, list.size()).forEach(System.out::println);
                        break;
                    case 7:
                        double interest = bank.addInterest(readText(sc, "Account number: "));
                        System.out.printf("Interest of Rs.%.2f added.%n", interest);
                        break;
                    case 8:
                        List<Account> all = bank.getAllAccounts();
                        if (all.isEmpty()) {
                            System.out.println("No accounts yet.");
                        }
                        all.forEach(System.out::println);
                        break;
                    case 9:
                        System.out.println("Statement saved to " + bank.exportStatement(readText(sc, "Account number: ")));
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Please choose a number from the menu.");
                }
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
        System.out.println("Thank you for banking with us!");
    }

    private static String readText(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
