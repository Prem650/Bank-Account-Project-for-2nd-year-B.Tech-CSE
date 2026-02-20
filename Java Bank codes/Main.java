import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService service = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Create Account\n2.Deposit\n3.Withdraw\n4.Display\n5.Loan Check\n6.Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Account No: ");
                        int accNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();
                        service.createAccount(accNo, name, bal);
                        break;

                    case 2:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        BankAccount acc = service.searchAccount(accNo);
                        if (acc != null) {
                            System.out.print("Amount: ");
                            acc.deposit(sc.nextDouble());
                            System.out.println("Deposit successful!");
                        }
                        break;

                    case 3:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        acc = service.searchAccount(accNo);
                        if (acc != null) {
                            System.out.print("Amount: ");
                            acc.withdraw(sc.nextDouble());
                            System.out.println("Withdrawal successful!");
                        }
                        break;

                    case 4:
                        service.displayAccounts();
                        break;

                    case 5:
                        System.out.print("Account No: ");
                        accNo = sc.nextInt();
                        acc = service.searchAccount(accNo);
                        if (acc != null) {
                            System.out.println(service.checkLoanEligibility(acc.getBalance())
                                ? "Eligible for Loan"
                                : "Not Eligible for Loan");
                        }
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        System.exit(0);
                }
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}