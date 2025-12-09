import java.util.Scanner;
public class Account {
	double balance=0.0;
	String name;
	int age;
    public void get_acc_details() {
        System.out.println("Name: " + name + " Age: " + age);
    }

    public void is_eligible(int age) {
        if (age <= 18) {
            System.out.println("You're not eligible to create an account");
        } else {
            System.out.println("Account created successfully");
        }
    }

    public double get_withdraw(double amount) {
        if (amount<=balance) {
            System.out.println("Insufficient Balance");
        } else {
			balance-=amount;
            System.out.println("Remaining Balance: " +balance);
        }
    }
	
    public static void main(String[] args) {
		Account acc=new Account();
		Scanner sc=new Scanner(System.in);
        System.out.println("Enter your Name:");
		acc.name=sc.nextLine();
		System.out.println("Enter your Age:");
		acc.age=sc.nextInt();
		acc.get_acc_details();
		sc.close();
    }
}
