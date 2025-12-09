import java.util.Scanner;

public class ATMExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pin = 1234;
        int enteredpin;
        double balance = 1000.00;

        do {
            System.out.println("Enter your 4-digit pin:");
            enteredpin = sc.nextInt();
        } while (pin != enteredpin);

        System.out.println("Pin accepted successfully\n");

        for (int i = 1; i <= 3; i++) {
            System.out.println("Transaction #" + i);
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Current balance: ₹" + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdraw = sc.nextDouble();

                    if (balance < withdraw) {
                        System.out.println("Insufficient funds");
                    } else {
                        balance -= withdraw;
                        System.out.println("Current balance after withdrawal: ₹" + balance);
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using the ATM.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }

            System.out.println();
        }

        while (balance > 0) {
            System.out.println("You still have ₹" + balance + ". Spend wisely!");
            balance = 0; // simulate full usage
        }

        System.out.println("Your balance is now ₹" + balance);
        sc.close();
    }
}
