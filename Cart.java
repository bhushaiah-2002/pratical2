import java.util.Scanner;
public class Cart{
	public static void main(String[] args){
		Others o=new Others();
		o.get_info("HDFC bank","hyd",12345666);
		o.cust_info("Anu","savings",10000.00);
		o.others_info("Educational",500000.00);
	}
}
class Bank{
	void get_info(String name,String branch,int ifsc_code){
		System.out.println(name + ", " + branch + ", " + ifsc_code);
	}
}
class Customer extends Bank{
	void cust_info(String name,String acc_type,double bal){
		System.out.println(name + ", " + acc_type + ", " + bal);
	}
}
class Others extends Customer{
	 void others_info(String loan,double amt){
		System.out.println(loan+ ", " + amt);
	}
}