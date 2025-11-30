import java.util.Scanner;

public class BankAccount {
	int initial;
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		BankAccount obj=new BankAccount();
		
		System.out.print("Enter your Account number: ");
		long acc=obj.sc.nextLong(); 
		System.out.print("Initial amount: ");
		obj.initial = obj.sc.nextInt(); 
		while(true)
		{
		System.out.println("Choose One:");
		System.out.println("1. withdraw\n2. Deposit\n3. CheckBalance");
		System.out.println();
		int choice=obj.sc.nextInt();
		if(choice==1)
		{
			obj.withdraw();
			break;
			
		}
		else if(choice==2)
		{
			obj.Deposit();
			break;
		}
		else if(choice==3)
		{
			obj.checkbalance();
			break;
		}
		else
		{
			System.out.println("Invalid input!");
		}
		}
	}
	 void withdraw()
	{
		System.out.print("Enter withdrawl amount: ");
		int wd=sc.nextInt();
		System.out.println("Your "+wd+" is successfully withdraw from your account");
		initial=initial-wd;
		System.out.println("Your current balance is: "+initial);
		
	}
	 void Deposit()
	 {
		 System.out.print("Enter deposit amount: ");
		 int dep=sc.nextInt();
		 System.out.println(dep+" has been successfully deposited");
		 initial=initial+dep;
		 System.out.println("Your current balance is: "+initial);
	 }
	 void checkbalance()
	 {
		 System.out.println("Your current balance: "+initial);
	 }

}
