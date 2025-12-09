import java.util.Scanner;
public class ATM{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int pin=1234;
		int enteredpin;
		double balance=1000.00;
		do{
			System.out.println("Enter you 4-digit pin:");
			enteredpin=sc.nextInt();
		}while(pin!=enteredpin);
		System.out.println("Pin accepted successfully\n");
		for(int i=0;i<=3;i++){
			System.out.println("Tranactions"+i);
			System.out.println("1.Check Balance");
			System.out.println("2.withdraw");
			System.out.println("3.Exit");
			System.out.println("Choose option:");
			int option=sc.nextInt();
			switch(option){
				case 1:
					System.out.println("Current balance:"+balance);
					break;
				case 2:
					System.out.println("Enter amount to withdraw:");
					double withdraw=sc.nextDouble();
					if(balance<withdraw){
						System.out.println("Insufficient funds");
					}
					else{
						balance-=withdraw;
						System.out.println("current balance after withdraw"+balance);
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
		while(balance>0){
			System.out.println("Still you have:"+balance);
			balance=0;
		}
		sc.close();
	}
	
}