import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. View Transactions");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Type (Savings/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Initial Deposit: ");
                    double dep = sc.nextDouble();

                    Account acc = bank.createAccount(name, type, dep);
                    System.out.println("Account Created! Account No: " + acc.getAccountNumber());
                    break;

                case 2:
                    System.out.print("Account No: ");
                    int a = sc.nextInt();
                    Account acc1 = bank.getAccount(a);
                    if (acc1 != null) acc1.showDetails();
                    else System.out.println("Not Found");
                    break;

                case 3:
                    System.out.print("Account No: ");
                    int ad = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    bank.deposit(ad, amt);
                    System.out.println("Deposited Successfully");
                    break;

                case 4:
                    System.out.print("Account No: ");
                    int aw = sc.nextInt();
                    System.out.print("Amount: ");
                    double wamt = sc.nextDouble();
                    if (bank.withdraw(aw, wamt))
                        System.out.println("Withdraw Successful");
                    else
                        System.out.println("Insufficient Balance");
                    break;

                case 5:
                    System.out.print("From Account: ");
                    int f = sc.nextInt();
                    System.out.print("To Account: ");
                    int t = sc.nextInt();
                    System.out.print("Amount: ");
                    double tamt = sc.nextDouble();

                    if (bank.transfer(f, t, tamt))
                        System.out.println("Transfer Successful");
                    else
                        System.out.println("Transfer Failed");
                    break;

                case 6:
                    System.out.print("Account No: ");
                    int tr = sc.nextInt();
                    Account at = bank.getAccount(tr);
                    if (at != null) at.showTransactions();
                    else System.out.println("Not Found");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
